package application;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class EditProduct {
	@FXML
    private TextField count;
	 
	private String id;

    @FXML
    private Label message;

    @FXML
    private TextField name;

    @FXML
    private TextField pic;

    @FXML
    private Button saveButton;
    @FXML
    private Button deleteProduct;
    
    private Connection connection;
    
    public void setProductID(String id) {
    	this.id = id;
    }
    
    public void editProduct() throws IOException {
    	String countText = count.getText();
    	String nameText = name.getText();
    	String picText = pic.getText();
    	
    	if (countText == "" || nameText == "" || picText == "") {
    		message.setText("Fill all fields!");
    	} else {
    		try {
                // Establish connection to the database
    			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/homework", "root", "");

                String sql = "UPDATE products SET name = ?, pic = ?, count = ? WHERE id = ?";
                PreparedStatement statement = connection.prepareStatement(sql);
                statement.setString(1, nameText);
                statement.setString(2, picText);
                statement.setString(3, countText);
                statement.setString(4, this.id);

                int rowsAffected = statement.executeUpdate();
                
                if (rowsAffected > 0) {
                	Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#saveButton");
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
                e.printStackTrace();
            }
    	}
    }
    
    
    public void deleteProduct() throws IOException {
    	//deleteProduct
    	 try {
             // Establish connection to the database
    		 connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/homework", "root", "");

             // Prepare SQL statement to delete product
             String sql = "DELETE FROM products WHERE id = ?";
             PreparedStatement statement = connection.prepareStatement(sql);
             statement.setString(1, this.id);

             // Execute the delete statement
             int rowsAffected = statement.executeUpdate();
             if (rowsAffected > 0) {
            	 Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#deleteProduct");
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
             e.printStackTrace();
         }
    }
    
    public void loadProduct(String id) throws IOException {
    	try {
	    	connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/homework", "root", "");
	
	        // Retrieve products from the database
	        ResultSet resultSet = connection.createStatement().executeQuery("SELECT * FROM products where id = " + id);
	        while (resultSet.next()) {
	        	name.setText(resultSet.getString("name"));
	        	pic.setText(resultSet.getString("pic"));
	        	count.setText(resultSet.getString("count"));
	        }
    	} catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

