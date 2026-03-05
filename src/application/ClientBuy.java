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
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;


public class ClientBuy {
	@FXML
    private TableView<ObservableList<StringProperty>> productTableView;

    @FXML
    private TableColumn<ObservableList<StringProperty>, String> idColumn;

    @FXML
    private TableColumn<ObservableList<StringProperty>, String> nameColumn;

    @FXML
    private TableColumn<ObservableList<StringProperty>, String> picColumn;

    @FXML
    private TableColumn<ObservableList<StringProperty>, String> countColumn;
    
    @FXML
    private Label message;
    
    @FXML
    private Button addProduct;
    
    private String id;
    
    public void setCustomerId(String id) {
    	this.id = id;
    }
    
    public void initialize() {
    	idColumn.setCellValueFactory(param -> param.getValue().get(0));
        nameColumn.setCellValueFactory(param -> param.getValue().get(1));
        picColumn.setCellValueFactory(param -> param.getValue().get(2));
        countColumn.setCellValueFactory(param -> param.getValue().get(3));
        
        productTableView.getSelectionModel().setSelectionMode(javafx.scene.control.SelectionMode.MULTIPLE);
        
        loadProducts();
        
    }
    private Connection connection;
    // Load products from the database and populate the TableView
    private void loadProducts() {
        try {
            // Establish connection to the database
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/homework", "root", "");

            // Retrieve products from the database
            ResultSet resultSet = connection.createStatement().executeQuery("SELECT * FROM products");
            while (resultSet.next()) {
            	ObservableList<StringProperty> row = FXCollections.observableArrayList();
                row.add(new SimpleStringProperty(resultSet.getString("id")));
                row.add(new SimpleStringProperty(resultSet.getString("name")));
                row.add(new SimpleStringProperty(resultSet.getString("pic")));
                row.add(new SimpleStringProperty(resultSet.getString("count")));
                productTableView.getItems().add(row);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void addOrder() throws IOException {
    	ObservableList<ObservableList<StringProperty>> selectedItems = productTableView.getSelectionModel().getSelectedItems();
    	
    	String[] selectedNamesArray = new String[selectedItems.size()];
    	
    	int index = 0;
		for (ObservableList<StringProperty> item : selectedItems) {
    		StringProperty nameProperty = item.get(0); // Assuming name is the second column
    	    String name = nameProperty.get();

    	    // Append the name to the StringBuilder
    	    selectedNamesArray[index++] = name;
    	}
		
		try {
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/homework", "root", "");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        // Prepare SQL statement to insert product
        String sql = "INSERT INTO orders (client_id, order_id) VALUES (?, ?)";
        PreparedStatement statement;
		try {
			statement = connection.prepareStatement(sql);
			statement.setString(1, this.id);
            statement.setString(2, String.join(",", selectedNamesArray));

            // Execute the insert statement
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected > 0) {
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
