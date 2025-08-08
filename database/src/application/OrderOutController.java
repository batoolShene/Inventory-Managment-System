package application;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.util.Map;

public class OrderOutController {
	private Main Application = new Main();
	private OrderOutController OrderOutController;

	public void setMain(Main Application, OrderOutController OrderOutController) {
		this.Application = Application;
		this.OrderOutController = OrderOutController;
	}

	@FXML
	private TableView<Map<String, Object>> orderOUT_table;
	@FXML
	private Button AddOrderOut_bt1;
	@FXML
	private TextField CustomerID_OrderOut_tf;
	@FXML
	private Button RemoveOrderOut_bt2;
	@FXML
	private Button SaveOrderOut_bt;
	@FXML
	private Button ReviewOrderout_bt21;

	@FXML
	private TableColumn<Map<String, Object>, String> itemNameColumn;
	@FXML
	private TableColumn<Map<String, Object>, String> itemIdColumn;

	@FXML
	private TableColumn<Map<String, Object>, Integer> quantityColumn;
	@FXML
	private TableColumn<Map<String, Object>, Integer> totalPriceColumn;

	@FXML
	public void RemoveOrderout_action(ActionEvent event) throws IOException {
		if (orderOUT_table.getSelectionModel().getSelectedItem() == null) {
			Application.error("Select the item you need to Delete");
			return; 
		}
		
		Map<String, Object> selectedItem = orderOUT_table.getSelectionModel().getSelectedItem();

		
		String itemId = (String) selectedItem.get("itemIdColumn");

		
		orderOUT_table.getItems().remove(selectedItem);
	}

	@FXML
	public void AddOrderout_action(ActionEvent event) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("AddOrderOut.fxml"));
			Parent root = loader.load();

			AddOrderOutController addController = loader.getController();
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
	void SaveOrderOUT_action(ActionEvent event)
			throws NumberFormatException, ClassNotFoundException, SQLException, IOException {
		try {
			if (orderOUT_table.getItems().isEmpty()) {
				Application.error("There is no item in this order.");
			}
			if (CustomerID_OrderOut_tf.getText().equals("")) {
				Application.error("The Customer id is empty.");
			} else {
				LocalDate today = LocalDate.now();

				LocalDateTime currentDateTime = LocalDateTime.now();
				Statement st = Application.getCon().createStatement();
				
				int rs = st.executeUpdate("INSERT INTO orders (id_customer, id_supplier, Entry_Date, order_type) "
						+ "VALUES (" + CustomerID_OrderOut_tf.getText() + ", null, '" + today.toString() + "', 'out')");

				for (Map<String, Object> row : orderOUT_table.getItems()) {
					ResultSet rw = st.executeQuery(
							"SELECT * FROM orders WHERE id_customer =" + CustomerID_OrderOut_tf.getText());
					while (rw.next()) {
						if (rw.isLast())
							break;
					}
					int rb = st.executeUpdate("INSERT INTO orderitem (order_id, item_id, total_price, item_quantity) "
							+ "VALUES (" + rw.getInt(1) + ", " + Integer.parseInt(row.get("itemIdColumn").toString())
							+ ", " + Integer.parseInt(row.get("totalPriceColumn").toString()) + ", "
							+ Integer.parseInt(row.get("quantityColumn").toString()) + ")");
					st.executeUpdate("UPDATE inventory SET item_quantity = item_quantity -" + row.get("quantityColumn")
							+ " WHERE item_id =" + row.get("itemIdCoulmn"));

				}
			}
		} catch (SQLIntegrityConstraintViolationException e) {
			int errorCode = e.getErrorCode();
			if (errorCode == 1452) {

				Application.error("The Customer id you entered does not exist.");
			}
		}
		orderOUT_table.getItems().clear();
	}

	@FXML
	void initialize() {
		itemIdColumn
				.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue().get("itemIdColumn")));
		totalPriceColumn.setCellValueFactory(
				data -> new SimpleIntegerProperty((Integer) data.getValue().get("totalPriceColumn")).asObject());

		quantityColumn.setCellValueFactory(
				data -> new SimpleIntegerProperty((Integer) data.getValue().get("quantityColumn")).asObject());

		itemNameColumn
				.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue().get("itemNameColumn")));

		orderOUT_table.setItems(FXCollections.observableArrayList());
	}

	public void addItemToTable(Map<String, Object> newItem) {
		orderOUT_table.getItems().add(newItem);
	}

	@FXML
	void ReviewOrderout_action(ActionEvent event) throws Exception {
		FXMLLoader loader = new FXMLLoader(getClass().getResource("showOrderOUT.fxml"));
		Parent root = loader.load();

		showOrderOUTController showOrderOUTController = loader.getController();
		showOrderOUTController.setMain(Application, this);
		showOrderOUTController.Add_to_Table("");

		Stage stage = new Stage();
		stage.initModality(Modality.APPLICATION_MODAL);
		stage.setScene(new Scene(root));
		stage.showAndWait();
	}

}