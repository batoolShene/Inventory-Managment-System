package application;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

import javafx.event.ActionEvent;

public class loginController {
	public void setMain(Main Application) {
		this.Application = Application;
	}
	static User user = new User("BMAY", "12345");
	private Main Application;

	private Stage stage;
	private Scene scene;
	private Parent root;
	@FXML
	private TextField loginUsername_tf;
	@FXML
	private TextField loginPassword_tf;
	@FXML
	private Button Login_bt;

	@FXML
	void Login_action(ActionEvent event) throws IOException {
		if (loginUsername_tf.getText().equals(user.getUserName()))
			if( loginPassword_tf.getText().equals(user.getPassword())) {

			if (Application != null) 
				Application.changeScene("scenehome");
			}else {
				Application.error("WRONG Password");
			}
		else {
			Application.error("Invalid User");
		}
		
	}
}
