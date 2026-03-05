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
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class ShowCustomers {
	@FXML
    private TableView<ObservableList<StringProperty>> customersTable;

    @FXML
    private TableColumn<ObservableList<StringProperty>, String> idColumn;

    @FXML
    private TableColumn<ObservableList<StringProperty>, String> nameColumn;

    @FXML
    private TableColumn<ObservableList<StringProperty>, String> roleColumn;
    
    @FXML
    private Label message;
    
    @FXML
    private Button addCustomer;

	public void initialize() {
		idColumn.setCellValueFactory(param -> param.getValue().get(0));
	    nameColumn.setCellValueFactory(param -> param.getValue().get(1));
	    roleColumn.setCellValueFactory(param -> param.getValue().get(2));
	    
	    
	    loadCustomers();
	    
	    customersTable.setOnMouseClicked(this::handleRowDoubleClick);
	}
	private Connection connection;
// Load products from the database and populate the TableView
	private void loadCustomers() {
	    try {
	        // Establish connection to the database
	        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/homework", "root", "");
	
	        // Retrieve products from the database
	        ResultSet resultSet = connection.createStatement().executeQuery("SELECT * FROM users");
	        while (resultSet.next()) {
	        	ObservableList<StringProperty> row = FXCollections.observableArrayList();
	            row.add(new SimpleStringProperty(resultSet.getString("id")));
	            row.add(new SimpleStringProperty(resultSet.getString("username")));
	            
	            if (resultSet.getString("role").equals("1")) {
	            	row.add(new SimpleStringProperty("Customer"));
	            } else {
	            	row.add(new SimpleStringProperty("Admin"));
	            }
	            
	            customersTable.getItems().add(row);
	        }
	        
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

	private void handleRowDoubleClick(MouseEvent event) {
	    if (event.getButton().equals(MouseButton.PRIMARY) && event.getClickCount() == 2) {
	        ObservableList<StringProperty> selectedItem = customersTable.getSelectionModel().getSelectedItem();
	        if (selectedItem != null) {
	            String productID = selectedItem.get(0).get(); // Assuming product ID is in the first column
	            
	            Parent root;
				try {
					TableView<?> button = (TableView<?>) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#customersTable");
	                Stage currentStage = (Stage) button.getScene().getWindow();
	                currentStage.close();
					
					FXMLLoader loader = new FXMLLoader(getClass().getResource("editCustomer.fxml"));
		            root = loader.load();
		            editCustomer editCustomerController = loader.getController();
		         
		            editCustomerController.setCustomerID(productID);
		            editCustomerController.loadCustomer(productID);
		            
		            Stage newStage = new Stage();
		            Scene scene = new Scene(root, 400, 400);
		            newStage.setScene(scene);
		            newStage.show();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	    		
	        }
	    }
	}
	
	public void goBack() throws IOException {
		Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#goBack");
        Stage currentStage = (Stage) button.getScene().getWindow();
        currentStage.close();
    	
    	Parent root = FXMLLoader.load(getClass().getResource("admin.fxml"));
		Stage newStage = new Stage();
		Scene scene = new Scene(root,400,400);
		newStage.setScene(scene);
		newStage.show();
	}
	
	public void addCustomer() throws IOException {
		Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#goBack");
        Stage currentStage = (Stage) button.getScene().getWindow();
        currentStage.close();
    	
    	Parent root = FXMLLoader.load(getClass().getResource("addCustomer.fxml"));
		Stage newStage = new Stage();
		Scene scene = new Scene(root,400,400);
		newStage.setScene(scene);
		newStage.show();
	}
}
