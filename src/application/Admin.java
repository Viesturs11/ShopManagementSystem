package application;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class Admin {
	@FXML
    private Button products;

	public void products() throws IOException {
		Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#products");
        Stage currentStage = (Stage) button.getScene().getWindow();
        currentStage.close();
        
        Parent root = FXMLLoader.load(getClass().getResource("showProducts.fxml"));
		Stage newStage = new Stage();
		Scene scene = new Scene(root,400,400);
		newStage.setScene(scene);
		newStage.show();
    }
	
	public void loadCustomers() throws IOException {
		Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#customers");
        Stage currentStage = (Stage) button.getScene().getWindow();
        currentStage.close();
        
        Parent root = FXMLLoader.load(getClass().getResource("showCustomers.fxml"));
		Stage newStage = new Stage();
		Scene scene = new Scene(root,400,400);
		newStage.setScene(scene);
		newStage.show();
    }
	
	public void showOrders() throws IOException {
		Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#showOrders");
        Stage currentStage = (Stage) button.getScene().getWindow();
        currentStage.close();
        
        Parent root = FXMLLoader.load(getClass().getResource("orderList.fxml"));
		Stage newStage = new Stage();
		Scene scene = new Scene(root,400,400);
		newStage.setScene(scene);
		newStage.show();
	}
	
	public void goBack() throws IOException {
		Button button = (Button) Stage.getWindows().filtered(window -> window.isFocused()).get(0).getScene().getRoot().lookup("#goBack");
        Stage currentStage = (Stage) button.getScene().getWindow();
        currentStage.close();
        
        Parent root = FXMLLoader.load(getClass().getResource("login.fxml"));
		Stage newStage = new Stage();
		Scene scene = new Scene(root,400,400);
		newStage.setScene(scene);
		newStage.show();
	}
}
