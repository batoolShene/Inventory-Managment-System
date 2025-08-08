package application;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;

import javafx.scene.control.TableView;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class scene_itemController {
	private Main Application = new Main();

	public void setMain(Main Application) {
		this.Application = Application;
	}

	public TableView<Map<String, Object>> getItemTable() {
		return ItemTable;
	}
    @FXML
    private Label countitem_lb;
	@FXML
	private Button additem_bt;
	@FXML
	private Button deleteitem_bt;
	@FXML
	private Button searchitem_bt;
	@FXML
	private Button updateitem_bt;
	@FXML
	private TableView<Map<String, Object>> ItemTable;

	@FXML
	private TableColumn<Map<String, Object>, Integer> itemIdCoulmn;

	@FXML
	private TableColumn<Map<String, Object>, String> itemNameCoulmn;
	@FXML
	private TableColumn<Map<String, Object>, Integer> priceCoulmn;

	// Event Listener on Button[#additem_bt].onAction
	@FXML
	public void additem_action(ActionEvent event) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("additem.fxml"));
			Parent root = loader.load();

			additemController addController = loader.getController();
			addController.setMainController(this);

			Stage stage = new Stage();
			stage.initModality(Modality.APPLICATION_MODAL);
			stage.setScene(new Scene(root));
			stage.showAndWait();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void deleteitem_action(ActionEvent event) throws IOException, SQLException, ClassNotFoundException {
		Statement st = Application.getCon().createStatement();

		if (ItemTable.getSelectionModel().getSelectedItem() == null) {
			Application.error("Select the item you need to Delete");
		} else {

			st.executeUpdate("DELETE FROM item WHERE item_id = "
					+ ItemTable.getSelectionModel().getSelectedItem().get("item_id").toString());
		}
		ObservableList<Map<String, Object>> selectedItems = ItemTable.getSelectionModel().getSelectedItems();

		ItemTable.getItems().removeAll(selectedItems);
	}

	@FXML
	public void searchitem_action(ActionEvent event) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("SearchItem.fxml"));
			Parent root = loader.load();

			// Set the main controller reference
			SearchItemController addController = loader.getController();
			addController.setMainController(this);

			Stage stage = new Stage();
			stage.initModality(Modality.APPLICATION_MODAL);
			stage.setScene(new Scene(root));
			stage.showAndWait();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	public void updateitem_action(ActionEvent event) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("UpdateItem.fxml"));
			Parent root = loader.load();

			UpdateItemController updateController = loader.getController();
			updateController.setMainController(this);

			Stage stage = new Stage();
			stage.initModality(Modality.APPLICATION_MODAL);
			stage.setScene(new Scene(root));
			stage.showAndWait();
		} catch (IOException e) {
			e.printStackTrace();

		}
	}

	public void addItemToTable(String s) throws Exception {
		ItemTable.getItems().clear();
		Connection connection = Application.getCon();
		Statement st = connection.createStatement();
		ResultSet rs = st.executeQuery("SELECT * FROM item" + s);

		while (rs.next()) {
			Map<String, Object> data = new HashMap<>();
			data.put("item_id", rs.getInt("item_id"));
			data.put("item_name", rs.getString("item_name"));
			data.put("price", rs.getInt("price"));
			ItemTable.getItems().add(data);
		}

	}

	@FXML
	void initialize() throws Exception {
		itemIdCoulmn.setCellValueFactory(
				data -> new SimpleIntegerProperty((Integer) data.getValue().get("item_id")).asObject());

		itemNameCoulmn.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue().get("item_name")));

		priceCoulmn.setCellValueFactory(
				data -> new SimpleIntegerProperty((Integer) data.getValue().get("price")).asObject());
		ItemTable.setItems(FXCollections.observableArrayList());

	}

	public void itemcounter() throws ClassNotFoundException, SQLException {
		int count = 0;
		Statement st = Application.getCon().createStatement();
		ResultSet rs = st.executeQuery("SELECT * FROM item");
		while (rs.next()) {
			count++;
		}
		countitem_lb.setText(String.valueOf(count));
	}
}