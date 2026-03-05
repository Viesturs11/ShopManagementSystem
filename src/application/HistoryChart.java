package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import javafx.fxml.FXML;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;

public class HistoryChart {
	@FXML
    private LineChart<String, Number> productLineChart;

    @FXML
    private CategoryAxis xAxis;

    @FXML
    private NumberAxis yAxis;
    
    @FXML
    public void initialize() {
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Purchases");

        Map<String, Integer> data = fetchDataFromDatabase();
        for (Map.Entry<String, Integer> entry : data.entrySet()) {
            series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
        }

        productLineChart.getData().add(series);
    }

    private Map<String, Integer> fetchDataFromDatabase() {
        Map<String, Integer> data = new HashMap<>();
        String url = "jdbc:mysql://localhost:3306/homework";
        String user = "root";
        String password = "";

        String query = "SELECT p.name AS product_name, COUNT(*) AS order_count FROM products p JOIN orders o ON FIND_IN_SET(p.id, o.order_id) JOIN users u ON o.client_id = u.id WHERE u.id =  GROUP BY p.id;";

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
}
