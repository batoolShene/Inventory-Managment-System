package application;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;

import javafx.scene.control.TextField;

import java.io.IOException;

import javafx.event.ActionEvent;

import javafx.scene.control.Label;

public class sceneAcountController {
	@FXML
	private TextField CurrentPassword_tf;

	@FXML
	private TextField NewPassword_tf;

	@FXML
	private Button SaveAcount_bt;

	@FXML
	private Label acountName_lb;
	@FXML
	void saveAcount_action(ActionEvent event) throws IOException {
		FXMLLoader loader2 = new FXMLLoader(getClass().getResource("Sample.fxml"));
		Parent root2 = loader2.load();
		loginController sceneloginController = loader2.getController();
		
		String currentPassword = CurrentPassword_tf.getText();
		String newPassword = NewPassword_tf.getText();
		if (!currentPassword.isEmpty() && !newPassword.isEmpty()) {
			if (sceneloginController.user.getPassword().equals(currentPassword))
				sceneloginController.user.setPassword(newPassword);
		}
	}
	public  void changeacountName_lb(String s) {
		acountName_lb.setText(s);
	}
}
