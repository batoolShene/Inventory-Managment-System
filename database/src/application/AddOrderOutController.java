package application;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import javafx.event.ActionEvent;

public class AddOrderOutController {
	Main Application = new Main();
	OrderOutController o = new OrderOutController();

	@FXML
	private Button okAdditemOrderOUT_bt;
	@FXML
	private TextField AdditemOrderOUT_ID_tf;
	@FXML
	private TextField AddQuntityOrderOUT_tf;

	private OrderOutController mainController;

	public void setMainController(OrderOutController mainController) {
		this.mainController = mainController;
	}

	@FXML
	public void okAdditemOrderOUT_action(ActionEvent event) throws ClassNotFoundException, IOException, SQLException {
		   Statement inventoryStmt = Application.getCon().createStatement();
		    ResultSet inventoryRs = inventoryStmt.executeQuery("SELECT item_quantity FROM Inventory WHERE item_id = " + AdditemOrderOUT_ID_tf.getText());
		    if (inventoryRs.next()) {
		        int availableQuantity = inventoryRs.getInt("item_quantity");
		        if (Integer.parseInt(AddQuntityOrderOUT_tf.getText()) > availableQuantity) {
		            Application.error("You do not have this quantity in inventory");
		            inventoryRs.close();
		            inventoryStmt.close();
		            return; 
		        }
		    } else {
		        Application.error("The item you entered does not exist in inventory.");
		        inventoryRs.close();
		        inventoryStmt.close();
		        return; 
		    }
		    inventoryRs.close();
		    inventoryStmt.close();
		Statement stmt = Application.getCon().createStatement();
		ResultSet rs = stmt.executeQuery("SELECT * FROM Item where item_id= " + AdditemOrderOUT_ID_tf.getText());
		Map<String, Object> newItem = new HashMap<>();
		if (rs.next()) {
			try {
				newItem.put("itemIdColumn", AdditemOrderOUT_ID_tf.getText());
				newItem.put("itemNameColumn", rs.getString(2));

				int quantity = Integer.parseInt(AddQuntityOrderOUT_tf.getText());
				newItem.put("quantityColumn", quantity);
				newItem.put("totalPriceColumn", rs.getInt(3) * quantity);

				mainController.addItemToTable(newItem);

				((Stage) okAdditemOrderOUT_bt.getScene().getWindow()).close();
			} catch (NumberFormatException e) {
				newItem.put("Quantity", 0);
				Application.error("Invalid quantity input. Please enter a valid integer.");
			}
		} else {
			Application.error("the item you enterd does not exist");
		}
	}
}
