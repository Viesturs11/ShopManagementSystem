package application;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

public class ClientHistory {
	@FXML
    private TableView<ObservableList<StringProperty>> orderList;

    @FXML
    private TableColumn<ObservableList<StringProperty>, String> nameCustomer;

    @FXML
    private TableColumn<ObservableList<StringProperty>, String> namesProduct;
    
    private String id;
    @FXML
    private Label message;
    
    public void setCustomerId(String id) {
    	this.id = id;
    }
    
    public void initialize() {
    	nameCustomer.setCellValueFactory(param -> param.getValue().get(0));
        namesProduct.setCellValueFactory(param -> param.getValue().get(1));
    }
    
    private Connection connection;
    
    public void loadHistory() throws IOException {
        try {
        	
        	orderList.getItems().clear();
            // Establish connection to the database
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/homework", "root", "");

            // Retrieve products from the database
            ResultSet resultSet = connection.createStatement().executeQuery("SELECT u.username, GROUP_CONCAT(DISTINCT p.name ORDER BY p.id ASC SEPARATOR ', ') AS ordered_products FROM orders o JOIN users u ON o.client_id = u.id JOIN products p ON FIND_IN_SET(p.id, o.order_id) WHERE u.id = " + this.id +" GROUP BY o.client_id, o.order_id");
            
            
            while (resultSet.next()) {
            	ObservableList<StringProperty> row = FXCollections.observableArrayList();
                row.add(new SimpleStringProperty(resultSet.getString("u.username")));
                row.add(new SimpleStringProperty(resultSet.getString("ordered_products")));
                orderList.getItems().add(row);
            }
            
            
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void goBack() throws IOException {
    	Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#back");
        Stage currentStage = (Stage) button.getScene().getWindow();
        currentStage.close();
        
        Parent root;
		
        FXMLLoader loader = new FXMLLoader(getClass().getResource("customer.fxml"));
        root = loader.load();
        Customer CustomerController = loader.getController();
     
        CustomerController.setCustomerId(this.id);
        
        Stage newStage = new Stage();
        Scene scene = new Scene(root, 600, 400);
        newStage.setScene(scene);
        newStage.show();
    }
}
