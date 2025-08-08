package application;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class sceneOrderController {
	private Main Application = new Main();
	private sceneOrderController sceneOrderController;

	public void setMain(Main Application, sceneOrderController sceneOrderController) {
		this.Application = Application;
		this.sceneOrderController = sceneOrderController;
	}


	@FXML
	private Button AddOrderIn_bt1;

	@FXML
	private TextField CustomerID_OrderIn_tf;

	@FXML
	private TableView<Map<String, Object>> Orderin_table;

	@FXML
	private Button RemoveOrderIn_bt2;

	@FXML
	private Button SaveOrderIn_bt;

	@FXML
	private TableColumn<Map<String, Object>, String> itemIdCoulmn;

	@FXML
	private TableColumn<Map<String, Object>, String> itemNameCoulmn;
	@FXML
	private TableColumn<Map<String, Object>, Integer> quantityCoulmn;

	@FXML
	private TableColumn<Map<String, Object>, Integer> priceCoulmn;
	@FXML
	private Button reviewOrders;

	@FXML
	void RemoveOrderIn_action(ActionEvent event) throws IOException {
		if (Orderin_table.getSelectionModel().getSelectedItem() == null) {
			Application.error("Select the item you need to Delete");
		}
		ObservableList<Map<String, Object>> selectedItems = Orderin_table.getSelectionModel().getSelectedItems();

		Orderin_table.getItems().removeAll(selectedItems);
	}

	@FXML
	void SaveOrderIn_action(ActionEvent event)
			throws NumberFormatException, ClassNotFoundException, SQLException, IOException {
		try {
			if (Orderin_table.getItems().isEmpty()) {
				Application.error("There is no item in this order.");
			}
			if (CustomerID_OrderIn_tf.getText().equals("")) {
				Application.error("The supplier id is empty.");
			} else {
				LocalDate today = LocalDate.now();

				LocalDateTime currentDateTime = LocalDateTime.now();
				Statement st = Application.getCon().createStatement();
				int rs = st.executeUpdate(
						"INSERT INTO orders (id_customer, id_supplier, Entry_Date, order_type) VALUES (" + " null, '"
								+ CustomerID_OrderIn_tf.getText() + "', '" + today.toString() + "', 'in')");

				

				for (Map<String, Object> row : Orderin_table.getItems()) {
					ResultSet rw = st
							.executeQuery("SELECT * FROM orders WHERE id_supplier =" + CustomerID_OrderIn_tf.getText());
					while (rw.next()) {
						if (rw.isLast())
							break;
					}
					int rb = st.executeUpdate(
							"INSERT INTO orderitem (order_id, item_id, total_price, item_quantity) VALUES ("
									+ rw.getInt(1) + ", " + "'" + row.get("itemIdCoulmn") + "', "
									+ row.get("priceCoulmn") + ", " + row.get("quantityCoulmn") + ")");
					st.executeUpdate("UPDATE inventory SET item_quantity = item_quantity +" + row.get("quantityCoulmn")
                    + " WHERE item_id =" + row.get("itemIdCoulmn"));
				}
				Orderin_table.getItems().clear();
			}
		} catch (SQLIntegrityConstraintViolationException e) {
			int errorCode = e.getErrorCode();
			if (errorCode == 1452) {

				Application.error("The supplier id you entered does not exist.");
			}
		}

	}

	@FXML
	public void AddOrderIn_action(ActionEvent event) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("AddOrderin.fxml"));
			Parent root = loader.load();

			AddOrderinController addController = loader.getController();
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
	void initialize() {
		itemIdCoulmn
				.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue().get("itemIdCoulmn")));
		priceCoulmn.setCellValueFactory(
				data -> new SimpleIntegerProperty((Integer) data.getValue().get("priceCoulmn")).asObject());

		quantityCoulmn.setCellValueFactory(
				data -> new SimpleIntegerProperty((Integer) data.getValue().get("quantityCoulmn")).asObject());

		itemNameCoulmn
				.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue().get("itemNameCoulmn")));

		Orderin_table.setItems(FXCollections.observableArrayList());
	}

	public void addItemToTable(Map<String, Object> newItem) {
		Orderin_table.getItems().add(newItem);
	}

	@FXML
	void reviewOrders_actions(ActionEvent event) throws Exception {
	    FXMLLoader loader = new FXMLLoader(getClass().getResource("showOrders.fxml"));
	    Parent root = loader.load();
	    
	    ShowOrderController showOrderController = loader.getController();
	    showOrderController.setMain(Application, this);
	    showOrderController.Add_to_Table("");
	    
	    Stage stage = new Stage();
	    stage.initModality(Modality.APPLICATION_MODAL);
	    stage.setScene(new Scene(root));
	    stage.showAndWait();
	}

}
