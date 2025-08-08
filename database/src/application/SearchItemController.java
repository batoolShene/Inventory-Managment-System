package application;

import javafx.fxml.FXML;

import javafx.scene.control.Button;

import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.ResultSet;
import java.sql.Statement;

import javafx.event.ActionEvent;

public class SearchItemController {
    Main Application = new Main();
    private scene_itemController mainController;

    public void setMainController(scene_itemController mainController) {
        this.mainController = mainController;
    }

    @FXML
    private TextField SearchitemID_tf;
    @FXML
    private Button OKsearchitem_bt;

    // Event Listener on Button[#OKsearchitem_bt].onAction
    @FXML
    public void OKsearchitem_action(ActionEvent event) throws Exception {
    	mainController.addItemToTable(" WHERE item_id =" + SearchitemID_tf.getText());
		
		 ( (Stage)  OKsearchitem_bt.getScene().getWindow()).close();
    }

}