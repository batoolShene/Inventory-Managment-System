package application;

import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class InventoryController {
	private Main Application = new Main();

	public void setMain(Main Application) {
		this.Application = Application;
	}

	@FXML
	private TableView<Map<String, Object>> Inventory_table;

	@FXML
	private TextField Inventory_tf;

	@FXML
	private Button SearchInventory_bt;

	@FXML
	private TableColumn<Map<String, Object>, Integer> itemIdColumn;

	@FXML
	private TableColumn<Map<String, Object>, String> itemNameColumn;

	@FXML
	private TableColumn<Map<String, Object>, Integer> numOfProductColumn;



	@FXML
	private TableColumn<Map<String, Object>, Integer> quantityColumn;

	@FXML
	void SearchInventory_action(ActionEvent event) throws Exception {
		addItemToTable(" WHERE number_of_product =" + Inventory_tf.getText());
		
		
	}

	@FXML
	void initialize() throws SQLException, ClassNotFoundException {

		numOfProductColumn.setCellValueFactory(
				data -> new SimpleIntegerProperty((Integer) data.getValue().get("number_of_product")).asObject());
		itemIdColumn.setCellValueFactory(
				data -> new SimpleIntegerProperty((Integer) data.getValue().get("item_id")).asObject());
		itemNameColumn.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue().get("item_name")));
	
		quantityColumn.setCellValueFactory(
				data -> new SimpleIntegerProperty((Integer) data.getValue().get("item_quantity")).asObject());

		Inventory_table.setItems(FXCollections.observableArrayList());

	}

	public void addItemToTable(String s) throws Exception {
		Inventory_table.getItems().clear();
		Connection connection = Application.getCon();
		Statement st = connection.createStatement();
		Statement stmt = connection.createStatement();

		ResultSet rs = st.executeQuery("SELECT * FROM inventory" + s);
		ResultSet rw = stmt.executeQuery("SELECT * FROM item");

		while (rs.next()) {
			Map<String, Object> data = new HashMap<>();
			data.put("number_of_product", rs.getInt("number_of_product"));
			data.put("item_id", rs.getInt("item_id"));
			data.put("item_name", rs.getString("item_name"));
			data.put("item_quantity", rs.getInt("item_quantity"));
			
			while (rw.next()) {
				if(rw.getInt("item_id")==rs.getInt("item_id"))
				data.put("price", rw.getInt("price"));
			}
			Inventory_table.getItems().add(data);
		}

	}

}