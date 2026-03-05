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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

public class orderList {
	@FXML
    private TableView<ObservableList<StringProperty>> orderListView;

    @FXML
    private TableColumn<ObservableList<StringProperty>, String> idColumn;

    @FXML
    private TableColumn<ObservableList<StringProperty>, String> userColumn;
    
    @FXML
    private TableColumn<ObservableList<StringProperty>, String> orderItemsColumn;
    
    @FXML
    private TableColumn<ObservableList<StringProperty>, String> timeColumn;
    
    @FXML
    private Button goBack;
    
    private Connection connection;
    
    Drag objDrag = new Drag();
    
    public void initialize() {
    	idColumn.setCellValueFactory(param -> param.getValue().get(0));
    	userColumn.setCellValueFactory(param -> param.getValue().get(1));
    	orderItemsColumn.setCellValueFactory(param -> param.getValue().get(2));
    	timeColumn.setCellValueFactory(param -> param.getValue().get(3));
    	
    	objDrag.makeDraggable(orderListView);
        
        
        loadOrders();
    }
    
    private void loadOrders() {
    	 try {
         	
    		 orderListView.getItems().clear();
             // Establish connection to the database
             connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/homework", "root", "");

             // Retrieve products from the database
             ResultSet resultSet = connection.createStatement().executeQuery("SELECT u.username, GROUP_CONCAT(DISTINCT p.name ORDER BY p.id ASC SEPARATOR ', ') AS ordered_products, o.order_time AS time, o.id AS order_id FROM orders o JOIN users u ON o.client_id = u.id JOIN products p ON FIND_IN_SET(p.id, o.order_id) > 0 GROUP BY o.id ORDER BY o.order_time DESC LIMIT 1000;");
             
             while (resultSet.next()) {
             	ObservableList<StringProperty> row = FXCollections.observableArrayList();
             	 row.add(new SimpleStringProperty(resultSet.getString("order_id")));
                 row.add(new SimpleStringProperty(resultSet.getString("u.username")));
                 row.add(new SimpleStringProperty(resultSet.getString("ordered_products")));
                 row.add(new SimpleStringProperty(resultSet.getString("time")));
                 orderListView.getItems().add(row);
             }
             
         } catch (SQLException e) {
             e.printStackTrace();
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
}
