package application;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;

import java.io.IOException;
import java.sql.SQLException;

import javafx.event.ActionEvent;

import javafx.scene.layout.BorderPane;

public class SampleController {
	public void setMain(Main Application) {
		this.Application = Application;
	}

	private Main Application;

	@FXML
	private BorderPane homeBorderPane;
	@FXML
	private Button Customer_bt;

	@FXML
	private Button Supplier_bt;

	@FXML
	private Button acount_Bt;

	@FXML
	private Button inventory_bt;

	@FXML
	private Button item_Bt;

	@FXML
	private Button logout_bt;

	@FXML
	private Button orderin_bt;

	@FXML
	private Button orderout_bt;

	@FXML
	void Customer_action(ActionEvent event) throws Exception{
		FXMLLoader loader2 = new FXMLLoader(getClass().getResource("Customer.fxml"));
		Parent Customer = loader2.load();
		CustomerController sceneCustomerController = loader2.getController();
		sceneCustomerController.setMain(Application);
		sceneCustomerController.Add_to_Table("");
		

		homeBorderPane.setCenter(null);
		homeBorderPane.setCenter(Customer);
	}

	@FXML
	void Supplier_action(ActionEvent event) throws Exception {
		FXMLLoader loader2 = new FXMLLoader(getClass().getResource("Supplier.fxml"));
		Parent root2 = loader2.load();
		SupplierController sceneSupplierController = loader2.getController();
		sceneSupplierController.setMain(Application);
		sceneSupplierController.Add_to_Table("");
		homeBorderPane.setCenter(null);
		homeBorderPane.setCenter(root2);
	}

	@FXML
	void acount_action(ActionEvent event) throws Exception {

		FXMLLoader loader3 = new FXMLLoader(getClass().getResource("sceneAcount.fxml"));
		Parent root3 = loader3.load();
		sceneAcountController sceneAcountController = loader3.getController();

		homeBorderPane.setCenter(null);
		FXMLLoader loader2 = new FXMLLoader(getClass().getResource("login.fxml"));
		Parent root2 = loader2.load();
		loginController sceneloginController = loader2.getController();

		sceneAcountController.changeacountName_lb(sceneloginController.user.getUserName());
		homeBorderPane.setCenter(root3);

	}

	@FXML
	void inventory_action(ActionEvent event) throws Exception {
		FXMLLoader loader4 = new FXMLLoader(getClass().getResource("Inventory.fxml"));
		Parent root4 = loader4.load();
		InventoryController InventoryController = loader4.getController();
		InventoryController.addItemToTable("");
		InventoryController.setMain(Application);
		homeBorderPane.setCenter(null);
		homeBorderPane.setCenter(root4);
	}

	@FXML
	void item_action(ActionEvent event) throws Exception {
		FXMLLoader loader5 = new FXMLLoader(getClass().getResource("scene_item .fxml"));
		Parent root5 = loader5.load();
		scene_itemController scene_itemController = loader5.getController();
		scene_itemController.addItemToTable("");
		scene_itemController.itemcounter();
		scene_itemController.setMain(Application);
		homeBorderPane.setCenter(null);
		homeBorderPane.setCenter(root5);
	}

	@FXML
	void logout_action(ActionEvent event) throws Exception {

		if (Application != null) {
			Application.changeScene("login");
		}
	}

	@FXML
	void orderin_action(ActionEvent event) throws Exception {
		FXMLLoader loader6 = new FXMLLoader(getClass().getResource("sceneOrder.fxml"));
		Parent root6 = loader6.load();
		homeBorderPane.setCenter(null);
		homeBorderPane.setCenter(root6);
	}

	@FXML
	void orderout_action(ActionEvent event) throws Exception {
		FXMLLoader loader7 = new FXMLLoader(getClass().getResource("OrderOut.fxml"));
		Parent root7 = loader7.load();
		homeBorderPane.setCenter(null);
		homeBorderPane.setCenter(root7);
	}
}
