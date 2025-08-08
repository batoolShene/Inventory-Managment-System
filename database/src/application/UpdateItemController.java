package application;

import javafx.fxml.FXML;

import javafx.scene.control.Button;

import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.Statement;

import javafx.event.ActionEvent;

public class UpdateItemController {
	Main Application = new Main();

	@FXML
	private Button OKUpdateitem_bt;
	@FXML
	private TextField UpdateItemName_tf;
	@FXML
	private TextField UpdateItemPrice_tf;

	// Event Listener on Button[#OKUpdateitem_bt].onAction
	@FXML
	public void OKUpdateitem_action(ActionEvent event) throws Exception {

		try {
			Statement st = Application.getCon().createStatement();
			st.executeUpdate( "UPDATE Item SET item_name = '" + UpdateItemName_tf.getText() + "', price = "
					+ UpdateItemPrice_tf.getText() + " WHERE item_id = "
					+ mainController.getItemTable().getSelectionModel().getSelectedItem().get("item_id").toString());

			mainController.addItemToTable("");
		} catch (Exception e) {
			Application.error("you entre something wrong");
		}
		((Stage) OKUpdateitem_bt.getScene().getWindow()).close();

	}

	private scene_itemController mainController;

	public void setMainController(scene_itemController mainController) {
		this.mainController = mainController;
	}

}