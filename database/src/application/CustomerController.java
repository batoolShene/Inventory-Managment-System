package application;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class CustomerController {
	private Main Application;
	Stage searchCustomer = new Stage();
	Stage addCustomerStage = new Stage();
	Stage updateCustomer = new Stage();

	@FXML
	private TableColumn<Map<String, Object>, Integer> Balance_col;

	@FXML
	private TableColumn<Map<String, Object>, Integer> CustomerID_col;

	@FXML
	private TableView<Map<String, Object>> Customer_table;

	@FXML
	private TableColumn<Map<String, Object>, String> FirstName_col;

	@FXML
	private TableColumn<Map<String, Object>, String> LastName_col;

	@FXML
	private TableColumn<Map<String, Object>, String> Location_col;

	@FXML
	private TableColumn<Map<String, Object>, String> MiddleName_col;

	@FXML
	private TableColumn<Map<String, Object>, String> MobileNumber_col;

	@FXML
	private Button addCustomer_bt;
	@FXML
	private Button deleteCustomer_bt;
	@FXML
	private Button searchCustomer_bt;
	@FXML
	private Button updateCustomer_bt;

	public TableView<Map<String, Object>> getCustomer_table() {
		return Customer_table;
	}

	public void setMain(Main Application) {
		this.Application = Application;
	}

	@FXML
	public void initialize() throws SQLException {
		CustomerID_col.setCellValueFactory(
				data -> new SimpleIntegerProperty((Integer) data.getValue().get("id_customer")).asObject());
		FirstName_col.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue().get("first_name")));
		MiddleName_col
				.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue().get("middle_name")));
		LastName_col.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue().get("last_name")));
		MobileNumber_col
				.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue().get("mobile_number")));
		Location_col.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue().get("location")));
		Balance_col.setCellValueFactory(
				data -> new SimpleIntegerProperty((Integer) data.getValue().get("Balance")).asObject());

		Customer_table.setItems(FXCollections.observableArrayList());

	}

	@FXML
	public void addCustomer_action(ActionEvent event) throws Exception {

		FXMLLoader loader4 = new FXMLLoader(getClass().getResource("AddCustomer.fxml"));
		Parent root4 = loader4.load();
		AddCustomerController sceneCustomerController = loader4.getController();
		sceneCustomerController.setMain(Application, this);
		Scene sceneaddCustomer = new Scene(root4);
		addCustomerStage.setScene(sceneaddCustomer);
		addCustomerStage.show();

	}

	@FXML
	public void deleteCustomer_action(ActionEvent event) throws Exception {
		Statement st = Application.getCon().createStatement();

		if (Customer_table.getSelectionModel().getSelectedItem() != null) {
			st.executeUpdate("DELETE FROM Customer WHERE id_customer = "
					+ Customer_table.getSelectionModel().getSelectedItem().get("id_customer").toString());
			Add_to_Table("");
		} else {

			Application.error("Select the customer you need to Delete");
		}
	}

	@FXML
	public void searchCustomer_action(ActionEvent event) throws Exception {
		FXMLLoader loader4 = new FXMLLoader(getClass().getResource("SearchCustomer.fxml"));
		Parent root4 = loader4.load();
		SearchCustomerController sceneCustomerController = loader4.getController();
		sceneCustomerController.setMain(Application, this);
		Scene scenesearchCustomer = new Scene(root4);
		searchCustomer.setScene(scenesearchCustomer);
		searchCustomer.show();
	}

	@FXML
	public void updateCustomer_action(ActionEvent event) throws Exception {
		if (Customer_table.getSelectionModel().getSelectedItem() != null) {

			FXMLLoader loader4 = new FXMLLoader(getClass().getResource("UpdateCustomer.fxml"));
			Parent root4 = loader4.load();
			UpdateCustomerController sceneCustomerController = loader4.getController();
			sceneCustomerController.setMain(Application, this);
			sceneCustomerController.settext(
					Customer_table.getSelectionModel().getSelectedItem().get("first_name").toString(),
					Customer_table.getSelectionModel().getSelectedItem().get("middle_name").toString(),
					Customer_table.getSelectionModel().getSelectedItem().get("last_name").toString(),
					Customer_table.getSelectionModel().getSelectedItem().get("mobile_number").toString(),
					Customer_table.getSelectionModel().getSelectedItem().get("location").toString(),
					Customer_table.getSelectionModel().getSelectedItem().get("Balance").toString());
			Scene sceneupdateCustomer = new Scene(root4);
			updateCustomer.setScene(sceneupdateCustomer);
			updateCustomer.show();
		} else {
			Application.error("Select the Customer you need to update");
		}

	}

	public void Add_to_Table(String s) throws Exception {
		try {
			Customer_table.getItems().clear();
			Statement st = Application.getCon().createStatement();
			
			ResultSet rs = st.executeQuery("SELECT * FROM customer " + s);
	

			while (rs.next()) {
				Map<String, Object> newCustomer = new HashMap<>();
				newCustomer.put("id_customer", rs.getInt("id_customer"));
				newCustomer.put("first_name", rs.getString("first_name"));
				newCustomer.put("middle_name", rs.getString("middle_name"));
				newCustomer.put("last_name", rs.getString("last_name"));
				newCustomer.put("mobile_number", rs.getString("mobile_number"));
				newCustomer.put("location", rs.getString("location"));
				newCustomer.put("Balance", rs.getInt("Balance"));

				Customer_table.getItems().add(newCustomer);
			}

			}catch (Exception e) {
				Application.error("the Customer invalid");		}
		Customer_table.refresh();
	}

}
