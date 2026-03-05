package application;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RegisterClient {
    @FXML
    private Label message;

    @FXML
    private TextField password;

    @FXML
    private Button register;

    @FXML
    private TextField username;
    
    public void goBack() throws IOException {
    	Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#register");
        Stage currentStage = (Stage) button.getScene().getWindow();
        currentStage.close();
    	
    	Parent root = FXMLLoader.load(getClass().getResource("login.fxml"));
		Stage newStage = new Stage();
		Scene scene = new Scene(root,400,400);
		newStage.setScene(scene);
		newStage.show();
    }
    
    public void register() throws IOException {
    	String usernameText = username.getText();
    	String passwordText = password.getText();
    	
    	if (usernameText == "" || passwordText == "") {
    		message.setText("Please fill bouth fields");
    	} else {
    		Connection connection = null;
    		
    		try {
        		connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/homework", "root", "");
    			PreparedStatement statement = connection.prepareStatement("SELECT * FROM users WHERE username=?");
    			statement.setString(1, usernameText);
    	        ResultSet resultSet = statement.executeQuery();
    	        
    	        if (resultSet.next()) {
    	        	message.setText("Choose another username");
                } else {
                	try {
                        // Establish connection to the database
                        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/homework", "root", "");

                        // Prepare SQL INSERT statement
                        String sql = "INSERT INTO users (username, password) VALUES (?, ?)";
                        statement = connection.prepareStatement(sql);

                        // Set values for the parameters in the INSERT statement
                        statement.setString(1, usernameText);
                        statement.setString(2, passwordText);

                        // Execute the INSERT statement
                        int rowsInserted = statement.executeUpdate();
                        if (rowsInserted > 0) {
                        	Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#register");
                            Stage currentStage = (Stage) button.getScene().getWindow();
                            currentStage.close();
                            
                            Parent root = FXMLLoader.load(getClass().getResource("login.fxml"));
                    		Stage newStage = new Stage();
                    		Scene scene = new Scene(root,400,400);
                    		newStage.setScene(scene);
                    		newStage.show();
                    		
                    		Parent root1 = FXMLLoader.load(getClass().getResource("signup.fxml"));
                    		Stage newStage1 = new Stage();
                    		Scene scene1 = new Scene(root1,200,100);
                    		newStage1.setScene(scene1);
                    		newStage1.show();
                        }

                        // Close the connection
                        connection.close();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
        	} catch (SQLException e) {
    			// TODO Auto-generated catch block
    			e.printStackTrace();
    		}
    	}
    }

}
