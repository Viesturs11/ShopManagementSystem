package application;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
public class editCustomer {
	@FXML
    private TextField username;
	 
	private String id;

    @FXML
    private TextField password;
    
    @FXML
    private RadioButton role;

    @FXML
    private Button goBack;
    
    @FXML
    private Label message;
    
    @FXML
    private Button save;
    
    private Connection connection;
    
    public void setCustomerID(String id) {
    	this.id = id;
    }
    
    public void loadCustomer(String id) throws IOException {
    	try {
	    	connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/homework", "root", "");
	
	        // Retrieve products from the database
	        ResultSet resultSet = connection.createStatement().executeQuery("SELECT * FROM users where id = " + id);
	        while (resultSet.next()) {
	        	username.setText(resultSet.getString("username"));
	        	password.setText(resultSet.getString("password"));
	        	
	        	if (resultSet.getString("role").equals("2")) {
	        		role.setSelected(true);
	        	}
	        }
    	} catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void saveCustomer() throws IOException {
    	String usernameText = username.getText();
    	String passwordText = password.getText();
    	boolean isAdmin = role.isSelected();
    	
    	if (usernameText == "" || passwordText == "") {
    		message.setText("Fill all fields!");
    	} else {
    		try {
                // Establish connection to the database
    			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/homework", "root", "");

                String sql = "UPDATE users SET username = ?, password = ?, role = ? WHERE id = ?";
                PreparedStatement statement = connection.prepareStatement(sql);
                statement.setString(1, usernameText);
                statement.setString(2, passwordText);
                statement.setString(3, isAdmin ? "2" : "1");
                statement.setString(4, this.id);

                int rowsAffected = statement.executeUpdate();
                
                if (rowsAffected > 0) {
                	Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#save");
                    Stage currentStage = (Stage) button.getScene().getWindow();
                    currentStage.close();
                    
                    
                    Parent root = FXMLLoader.load(getClass().getResource("showCustomers.fxml"));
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
            } catch (SQLException e) {
                e.printStackTrace();
            }
    	}
    }
    
    public void deleteCustomer() throws IOException {
    	try {
            // Establish connection to the database
   		 connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/homework", "root", "");

            // Prepare SQL statement to delete product
            String sql = "DELETE FROM users WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, this.id);

            // Execute the delete statement
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected > 0) {
           	 Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#delete");
                Stage currentStage = (Stage) button.getScene().getWindow();
                currentStage.close();
                
                
                Parent root = FXMLLoader.load(getClass().getResource("showCustomers.fxml"));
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
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void goBack() throws IOException {
    	Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#goBack");
        Stage currentStage = (Stage) button.getScene().getWindow();
        currentStage.close();
    	
    	Parent root = FXMLLoader.load(getClass().getResource("showCustomers.fxml"));
		Stage newStage = new Stage();
		Scene scene = new Scene(root,400,400);
		newStage.setScene(scene);
		newStage.show();
    }
}
