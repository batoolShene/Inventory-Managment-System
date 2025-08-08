package application;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class reviewitemoutController {
	private Main Application = new Main();
	private showOrderOUTController ShowOrderController;

	public void setMain(Main Application, showOrderOUTController ShowOrderController) {
		this.Application = Application;
		this.ShowOrderController = ShowOrderController;
	}

	@FXML
	private TableColumn<Map<String, Object>, Integer> ItemId_col;

	@FXML
	private TableColumn<Map<String, Object>, String> ItemName_col;

	@FXML
	private TableView<Map<String, Object>> ItemTable;

	@FXML
	private TableColumn<Map<String, Object>, Integer> Quntity_col;



	

	@FXML
	public void initialize() throws SQLException {
		ItemId_col.setCellValueFactory(
				data -> new SimpleIntegerProperty((Integer) data.getValue().get("item_id")).asObject());
		ItemName_col.setCellValueFactory(data -> new SimpleStringProperty((String) data.getValue().get("item_name")));

		Quntity_col.setCellValueFactory(
				data -> new SimpleIntegerProperty((Integer) data.getValue().get("item_quantity")).asObject());

		ItemTable.setItems(FXCollections.observableArrayList());

	}

	



	public void Add_to_Table(String s) throws Exception {
		ItemTable.getItems().clear();
		Statement st = Application.getCon().createStatement();
		Statement stmt = Application.getCon().createStatement();
		Statement stm = Application.getCon().createStatement();

		String sa = ShowOrderController.getOrderin_table().getSelectionModel().getSelectedItem().get("order_id")
				.toString();
		 ResultSet r = st.executeQuery(
			        "SELECT * FROM orderitem WHERE order_id = " + sa );
		 while (r.next()) {
		ResultSet rw = stmt.executeQuery(
		        "SELECT * FROM orderitem WHERE order_id = " + sa + " AND item_id = " + r.getInt("item_id"));
		   
		    ResultSet rs = stm.executeQuery(
			        "SELECT * FROM item WHERE item_id = " +  r.getInt("item_id") );
		
		    
		    Map<String, Object> data = new HashMap<>();
		    data.put("item_id", r.getInt("item_id"));
		    if (rs.next()) 
		    data.put("item_name", rs.getString("item_name"));
		    
		    if (rw.next()) 
		        data.put("item_quantity", rw.getInt("item_quantity"));
		    

		    ItemTable.getItems().add(data);
		}
	
	}
}
