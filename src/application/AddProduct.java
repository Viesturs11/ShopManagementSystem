package application;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AddProduct {

    @FXML
    private Button addProduct;

    @FXML
    private TextField count;

    @FXML
    private Label message;

    @FXML
    private TextField name;

    @FXML
    private TextField pic;
    
    private Connection connection;

    public void addProduct() throws IOException {
    	String countText = count.getText();
    	String nameText = name.getText();
    	String picText = pic.getText();
    	
    	if (countText == "" || nameText == "" || picText == "") {
    		message.setText("Fill all fields!");
    	} else {
    		try {
				connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/homework", "root", "");
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

            // Prepare SQL statement to insert product
            String sql = "INSERT INTO products (name, pic, count) VALUES (?, ?, ?)";
            PreparedStatement statement;
			try {
				statement = connection.prepareStatement(sql);
				statement.setString(1, nameText);
	            statement.setString(2, picText);
	            statement.setString(3, countText);

	            // Execute the insert statement
	            int rowsAffected = statement.executeUpdate();
	            if (rowsAffected > 0) {
	            	Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#addProduct");
                    Stage currentStage = (Stage) button.getScene().getWindow();
                    currentStage.close();
                    
                    
                    Parent root = FXMLLoader.load(getClass().getResource("showProducts.fxml"));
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
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            
    	}
    }
    
    public void goBack() throws IOException {
	    String nameofthefile="showProducts.fxml";
		
		Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#goBack");
	    Stage currentStage = (Stage) button.getScene().getWindow();
	    currentStage.close();
	    
	    Parent root = FXMLLoader.load(getClass().getResource(nameofthefile));
		Stage newStage = new Stage();
		Scene scene = new Scene(root,400,400);
		newStage.setScene(scene);
		newStage.show();
    }
}
