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

public class showOrderOUTController {
	private Main Application = new Main();
	private OrderOutController sceneOrderController;

	public void setMain(Main Application, OrderOutController sceneOrderController) {
		this.Application = Application;
	}

	@FXML
	private TextField CustomerID_OrderOUT_tf;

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
	private TableColumn<Map<String, Object>, Integer> CustomerIdCoulmn;

	@FXML
	private TableColumn<Map<String, Object>, String> CustomerNameCoulmn;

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
		CustomerIdCoulmn.setCellValueFactory(
				data -> new SimpleIntegerProperty((Integer) data.getValue().get("id_customer")).asObject());
		CustomerNameCoulmn
				.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue().get("customer_name")));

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
		Add_to_Table("AND id_customer =" + CustomerID_OrderOUT_tf.getText());
	}

	@FXML
	void reviewItem_actions(ActionEvent event) throws Exception {
		Stage reviewitem = new Stage();
		FXMLLoader loader4 = new FXMLLoader(getClass().getResource("reviewitemout.fxml"));
		Parent root4 = loader4.load();
		reviewitemoutController reviewitemoutController = loader4.getController();
		reviewitemoutController.setMain(Application, this);
		reviewitemoutController.Add_to_Table("");
		Scene sceneaddCustomer = new Scene(root4);
		reviewitem.setScene(sceneaddCustomer);
		reviewitem.show();

	}

	public void Add_to_Table(String s) throws Exception {
		Orderin_table.getItems().clear();
		Statement st = Application.getCon().createStatement();
		Statement stmt = Application.getCon().createStatement();

		ResultSet rs = st.executeQuery("SELECT * FROM orders where order_type= 'out' " + s);

		while (rs.next()) {
			ResultSet rw = stmt.executeQuery("SELECT * FROM customer  ");

			Map<String, Object> data = new HashMap<>();
			data.put("order_id", rs.getInt("order_id"));

			data.put("id_customer", rs.getInt("id_customer"));
			while (rw.next()) {
				if (rw.getInt("id_customer") == rs.getInt("id_customer")) {
					break;
				}

			}
			data.put("customer_name",
					rw.getString("first_name") + " " + rw.getString("middle_name") + " " + rw.getString("last_name"));
			data.put("Entry_Date", rs.getString("Entry_Date"));

			Orderin_table.getItems().add(data);
		}

		rs.close();
		st.close();
	}
}