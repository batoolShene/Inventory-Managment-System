package application;

import java.sql.Statement;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddCustomerController {
	private Main Application;
	private CustomerController customerController;

	public void setMain(Main Application, CustomerController customerController) {
		this.Application = Application;
		this.customerController = customerController;
	}

	@FXML
	private TextField AddBalance_tf;

	@FXML
	private TextField AddCustomerName_tf;

	@FXML
	private TextField AddLocation_tf;

	@FXML
	private TextField AddMobileNumber_tf;

	@FXML
	private Button okAddCustomer_bt;

	@FXML
	void okAddCustomer_Action(ActionEvent event) throws Exception {
		Statement st = Application.getCon().createStatement();
		String[] name = AddCustomerName_tf.getText().split(" ");
		try {
			int rowsInserted = st.executeUpdate(
					"INSERT INTO customer (first_name, middle_name, last_name, mobile_number, location, balance) VALUES ('"
							+ name[0] + "', '" + name[1] + "', '" + name[2] + "', '" + AddMobileNumber_tf.getText()
							+ "', '" + AddLocation_tf.getText() + "', " + AddBalance_tf.getText() + ")");

			customerController.Add_to_Table("");
			((Stage) okAddCustomer_bt.getScene().getWindow()).close();

		} catch (Exception e) {
			Application.error("you entre something wrong");
		}
	}

}
