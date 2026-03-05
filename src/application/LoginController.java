package application;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;



public class LoginController {
	@FXML
    private Button loginButton;

    @FXML
    private TextField loginPassword;

    @FXML
    private TextField loginUsername;
    
    @FXML
    private Label message;
    
    @FXML
    private Button signUpButton;

    public void login() throws IOException {
    	String password = loginPassword.getText();
    	String username = loginUsername.getText();
    	Connection connection = null;
    	
    	try {
    		connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/homework", "root", "");
			PreparedStatement statement = connection.prepareStatement("SELECT * FROM users WHERE username=? AND password=?");
			statement.setString(1, username);
	        statement.setString(2, password);
	        ResultSet resultSet = statement.executeQuery();
	        
	        if (resultSet.next()) {
                String role = resultSet.getString("role");
                String id = resultSet.getString("id");
                String nameofthefile;
                if ("1".equals(role)) {
                	Parent root;
                	nameofthefile="customer.fxml";
                	Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#loginButton");
                    Stage currentStage = (Stage) button.getScene().getWindow();
                    currentStage.close();
					
					FXMLLoader loader = new FXMLLoader(getClass().getResource(nameofthefile));
		            root = loader.load();
		            Customer CustomerController = loader.getController();
		         
		            CustomerController.setCustomerId(id);
		            
		            Stage newStage = new Stage();
		            Scene scene = new Scene(root, 600, 400);
		            newStage.setScene(scene);
		            newStage.show();
                	
                } else {
                	nameofthefile="admin.fxml";
                	
                	Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#loginButton");
                    Stage currentStage = (Stage) button.getScene().getWindow();
                    currentStage.close();
                    
                    Parent root = FXMLLoader.load(getClass().getResource(nameofthefile));
            		Stage newStage = new Stage();
            		Scene scene = new Scene(root,400,400);
            		newStage.setScene(scene);
            		newStage.show();
                }
                
                
            } else {
                // Invalid credentials
                message.setText("Wrong username or password");
            }
    	} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    
    public void registerClient() throws IOException {
    	Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#signUpButton");
        Stage currentStage = (Stage) button.getScene().getWindow();
        currentStage.close();
        
        Parent root = FXMLLoader.load(getClass().getResource("registerClient.fxml"));
		Stage newStage = new Stage();
		Scene scene = new Scene(root,400,400);
		newStage.setScene(scene);
		newStage.show();
	}
    
    public void goBack() throws IOException {
    	
    }
}
