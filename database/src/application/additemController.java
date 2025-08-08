package application;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class additemController {
	Main Application = new Main();
	private scene_itemController mainController;

	public void setMainController(scene_itemController mainController) {
		this.mainController = mainController;
	}

	@FXML
	private TextField AdditemName_tf;

	@FXML
	private TextField Additem_ID_tf;

	@FXML
	private TextField Addprice_tf;

	@FXML
	private Button okAdditem_bt;

	@FXML
	void okAdditem_action(ActionEvent event) throws Exception {
		Statement stmt = Application.getCon().createStatement();
		int id = Integer.parseInt(Additem_ID_tf.getText());
		String name = AdditemName_tf.getText();
		int price = Integer.parseInt(Addprice_tf.getText());
try {
		 stmt.executeUpdate(
				"INSERT INTO item (item_id,item_name,price) VALUES (" + id + ",' " + name + "', " + price + ")");
		 stmt.executeUpdate(
					"INSERT INTO inventory (item_id,item_name,item_quantity) VALUES (" + id + ",' " + name + "', " + 0 + ")");
		ResultSet rs0 = stmt
				.executeQuery("SELECT * FROM item where item_id = " + Integer.parseInt(Additem_ID_tf.getText()));
		

					mainController.addItemToTable("");
					mainController.itemcounter();

					((Stage) okAdditem_bt.getScene().getWindow()).close();
				} catch (NumberFormatException e) {
					Application.error(" Please enter a correct input.");
				}
			
		}

	}

