package application;

import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javafx.application.Application;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class ShowOrderController {
	private Main Application = new Main();
	private sceneOrderController sceneOrderController;

	public void setMain(Main Application, sceneOrderController sceneOrderController) {
		this.Application = Application;
	}
	  @FXML
	    private TextField SupplierID_OrderIn_tf;
	@FXML
	private ResourceBundle resources;

	@FXML
	private URL location;

	@FXML
	private TableColumn<Map<String, Object>, Date> entryDateCoulmn;

	@FXML
	private TableColumn<Map<String, Object>, Integer> orderIdCoulmn;

	@FXML
	private Button reviewItem;
	@FXML
	private Button RemoveReviewOrderIn_bt2;

	@FXML
	private Button SearchReviewOrders;

	@FXML
	private TableColumn<Map<String, Object>, Integer> supplierIdCoulmn;

	@FXML
	private TableColumn<Map<String, Object>, String> supplierNameCoulmn;

	@FXML
	private TableView<Map<String, Object>> Orderin_table;

	public TableView<Map<String, Object>> getOrderin_table() {
		return Orderin_table;
	}



	@FXML
	void initialize() throws ClassNotFoundException, SQLException {
		Orderin_table.refresh();
		orderIdCoulmn.setCellValueFactory(
				data -> new SimpleIntegerProperty((Integer) data.getValue().get("order_id")).asObject());
		supplierIdCoulmn.setCellValueFactory(
				data -> new SimpleIntegerProperty((Integer) data.getValue().get("id_supplier")).asObject());
		supplierNameCoulmn
				.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue().get("supplier_name")));

		entryDateCoulmn.setCellValueFactory(cellData -> {
			Map<String, Object> rowData = cellData.getValue();
			String dateString = (String) rowData.get("Entry_Date");
			Date date = convertStringToDate(dateString);
			return new SimpleObjectProperty<>(date);
		});

	}

	private Date convertStringToDate(String dateString) {
		try {
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
			return dateFormat.parse(dateString);
		} catch (ParseException e) {

			e.printStackTrace();
			return null;
		}
	}

	@FXML
	void RemoveOrderIn_action(ActionEvent event) throws Exception {
		Statement st = Application.getCon().createStatement();
		Statement stmt = Application.getCon().createStatement();


		if (Orderin_table.getSelectionModel().getSelectedItem() != null) {
			stmt.executeUpdate("DELETE FROM orderitem WHERE order_id = "
					+ Orderin_table.getSelectionModel().getSelectedItem().get("order_id").toString());
			
			st.executeUpdate("DELETE FROM orders WHERE order_id = "
					+ Orderin_table.getSelectionModel().getSelectedItem().get("order_id").toString());
			Add_to_Table("");
		} else {

			Application.error("Select the customer you need to Delete");
		}
	}

	@FXML
	void SearchReviewOrders_actions(ActionEvent event) throws Exception {
		Add_to_Table("AND id_supplier =" + SupplierID_OrderIn_tf.getText());
	}

	@FXML
	void reviewItem_actions(ActionEvent event) throws Exception {
		Stage reviewitem = new Stage();
		FXMLLoader loader4 = new FXMLLoader(getClass().getResource("ReviewItemIN.fxml"));
		Parent root4 = loader4.load();
		ReviewItemINController ReviewItemINController = loader4.getController();
		ReviewItemINController.setMain(Application, this);
		ReviewItemINController.Add_to_Table("");
		Scene sceneaddCustomer = new Scene(root4);
		reviewitem.setScene(sceneaddCustomer);
		reviewitem.show();

	}

	public void Add_to_Table(String s) throws Exception {
		Orderin_table.getItems().clear();
		Statement st = Application.getCon().createStatement();
		Statement stmt = Application.getCon().createStatement();

		ResultSet rs = st.executeQuery("SELECT * FROM orders where order_type= 'in' "+ s);

		while (rs.next()) {
			ResultSet rw = stmt.executeQuery("SELECT * FROM supplier  ");

			Map<String, Object> data = new HashMap<>();
			data.put("order_id", rs.getInt("order_id"));

			data.put("id_supplier", rs.getInt("id_supplier"));
			while (rw.next()) {
				if (rw.getInt("id_supplier") == rs.getInt("id_supplier")) {
					break;
				}

			}
			data.put("supplier_name", rw.getString("supplier_name"));
			data.put("Entry_Date", rs.getString("Entry_Date"));

			Orderin_table.getItems().add(data);
		}

		rs.close();
		st.close();
	}
}