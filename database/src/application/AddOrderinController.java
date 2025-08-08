package application;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import javafx.event.ActionEvent;

public class AddOrderinController {
	Main Application = new Main();

	sceneOrderController o = new sceneOrderController();

	@FXML
	private TextField AddQuntityOrderin_tf;

	@FXML
	private TextField AdditemOrderin_ID_tf;

	@FXML
	private Button okAdditemOrderin_bt;
	private sceneOrderController mainController;

	public void setMainController(sceneOrderController mainController) {
		this.mainController = mainController;
	}

	@FXML
	public void okAdditemOrderin_action(ActionEvent event) throws ClassNotFoundException, IOException, SQLException {
		if (AdditemOrderin_ID_tf.getText().isEmpty() || AddQuntityOrderin_tf.getText().isEmpty()) {
			Application.error("you cant enter null value");
		} else {
			Statement stmt = Application.getCon().createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM item where item_id = " + AdditemOrderin_ID_tf.getText());
			Map<String, Object> newItem = new HashMap<>();
			if (rs.next()) {
				try {
					newItem.put("itemIdCoulmn", AdditemOrderin_ID_tf.getText());
					newItem.put("itemNameCoulmn", rs.getString(2));
					int quantity = Integer.parseInt(AddQuntityOrderin_tf.getText());
					newItem.put("quantityCoulmn", quantity);
					newItem.put("priceCoulmn", rs.getInt(3) * quantity);

					mainController.addItemToTable(newItem);

					((Stage) okAdditemOrderin_bt.getScene().getWindow()).close();
				} catch (NumberFormatException e) {
					newItem.put("Quantity", 0);
					Application.error("Invalid quantity input. Please enter a valid integer.");
				}
			} else {
				Application.error("the item you enterd does not exist, do want to add it ?");
				FXMLLoader loader = new FXMLLoader(getClass().getResource("error.fxml"));
				errorController sceneerrorController = loader.getController();

			}
		}
	}

}