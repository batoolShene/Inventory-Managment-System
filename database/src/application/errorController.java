package application;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;

import java.io.IOException;

import javafx.event.ActionEvent;

import javafx.scene.control.Label;
import javafx.stage.Stage;

public class errorController {
	@FXML
	private Button okerror_bt;
	@FXML
	private Label error_tf;

	// Event Listener on Button[#okerror_bt].onAction
	@FXML
	public void okAddCustomer_Action(ActionEvent event) {
		((Stage) okerror_bt.getScene().getWindow()).close();
	}

	public void error(String errorText) throws IOException {
	
		error_tf.setText(errorText);
	
	}

}