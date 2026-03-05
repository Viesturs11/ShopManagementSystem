package application;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

public class Customer {
	@FXML
    private LineChart<String, Number> productLineChart;

    @FXML
    private CategoryAxis xAxis;

    @FXML
    private NumberAxis yAxis;
	@FXML
    private TableView<ObservableList<StringProperty>> orderList;

    @FXML
    private TableColumn<ObservableList<StringProperty>, String> nameCustomer;

    @FXML
    private TableColumn<ObservableList<StringProperty>, String> namesProduct;
    
    @FXML
    private TableColumn<ObservableList<StringProperty>, String> time;
    
   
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
    private Button buyButton;
    
    @FXML
    private Button Back;
    

    
    

    private String id;
    
    public void setCustomerId(String id) {
    	this.id = id;
    }
    
    public void initialize() {
    	nameCustomer.setCellValueFactory(param -> param.getValue().get(0));
        namesProduct.setCellValueFactory(param -> param.getValue().get(1));
        time.setCellValueFactory(param -> param.getValue().get(2));
    	idColumn.setCellValueFactory(param -> param.getValue().get(0));
        nameColumn.setCellValueFactory(param -> param.getValue().get(1));
        picColumn.setCellValueFactory(param -> param.getValue().get(2));
        countColumn.setCellValueFactory(param -> param.getValue().get(3));
        
        productTableView.getSelectionModel().setSelectionMode(javafx.scene.control.SelectionMode.MULTIPLE);
        
        loadProducts();
        try {
			loadHistory();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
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
    
    public void buy() throws IOException {
    	Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#buyButton");
        Stage currentStage = (Stage) button.getScene().getWindow();
        currentStage.close();
        
        Parent root;
		
		FXMLLoader loader = new FXMLLoader(getClass().getResource("clientBuy.fxml"));
        root = loader.load();
        ClientBuy CustomerController = loader.getController();
     
        CustomerController.setCustomerId(this.id);
        
        Stage newStage = new Stage();
        Scene scene = new Scene(root, 600, 400);
        newStage.setScene(scene);
        newStage.show();
    }
    
    public void loadHistoryChart() throws IOException {
    	productLineChart.getData().clear();
    	XYChart.Series<String, Number> series = new XYChart.Series<>();
    	series.setName("Product purchases count");
    	 

         Map<String, Integer> data = fetchDataFromDatabase();
         for (Map.Entry<String, Integer> entry : data.entrySet()) {
             series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
         }

         productLineChart.getData().add(series);
    }
    public void goBack() throws IOException {
    	System.out.print("click");
    	Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#goBack");
        Stage currentStage = (Stage) button.getScene().getWindow();
        currentStage.close();
        
        Parent root;
		
        FXMLLoader loader = new FXMLLoader(getClass().getResource("login.fxml"));
        root = loader.load();
        
        Stage newStage = new Stage();
        Scene scene = new Scene(root, 400, 400);
        newStage.setScene(scene);
        newStage.show();
    }
    public void loadHistory() throws IOException {
    	
        try {
        	
        	orderList.getItems().clear();
            // Establish connection to the database
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/homework", "root", "");

            // Retrieve products from the database
            ResultSet resultSet = connection.createStatement().executeQuery("SELECT u.username, GROUP_CONCAT(DISTINCT p.name ORDER BY p.id ASC SEPARATOR ', ') AS ordered_products, o.order_time AS time FROM orders o JOIN users u ON o.client_id = u.id JOIN products p ON FIND_IN_SET(p.id, o.order_id) > 0 WHERE u.id = "+this.id+" GROUP BY o.id ORDER BY o.order_time DESC LIMIT 1000;");
            int count = 0;
            while (resultSet.next()) {
            	count++;
            	ObservableList<StringProperty> row = FXCollections.observableArrayList();
                row.add(new SimpleStringProperty(resultSet.getString("u.username")));
                row.add(new SimpleStringProperty(resultSet.getString("ordered_products")));
                row.add(new SimpleStringProperty(resultSet.getString("time")));
                orderList.getItems().add(row);
            }
            
            System.out.println(count);
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private Map<String, Integer> fetchDataFromDatabase() {
        Map<String, Integer> data = new HashMap<>();
        String url = "jdbc:mysql://localhost:3306/homework";
        String user = "root";
        String password = "";

        String query = "SELECT p.name AS product_name, COUNT(*) AS order_count FROM products p JOIN orders o ON FIND_IN_SET(p.id, o.order_id) JOIN users u ON o.client_id = u.id WHERE u.id = " + this.id + " GROUP BY p.id;";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                String productName = rs.getString("product_name");
                int purchaseCount = rs.getInt("order_count");
                data.put(productName, purchaseCount);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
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
		 try {
				loadHistory();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
    }
    
    
    public void order() throws IOException {
    	Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#order");
        Stage currentStage = (Stage) button.getScene().getWindow();
        currentStage.close();
        
        Parent root;
		
		FXMLLoader loader = new FXMLLoader(getClass().getResource("clientHistory.fxml"));
        root = loader.load();
        ClientHistory CustomerController = loader.getController();
     
        CustomerController.setCustomerId(this.id);
        
        Stage newStage = new Stage();
        Scene scene = new Scene(root, 600, 400);
        newStage.setScene(scene);
        newStage.show();
    }
}
