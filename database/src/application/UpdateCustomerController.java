package application;

import java.sql.Statement;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class UpdateCustomerController {
	private Main Application;
	private CustomerController customerController;

	public void setMain(Main Application, CustomerController customerController) {
		this.Application = Application;
		this.customerController = customerController;
	}

	@FXML
	private Button OKUpdateCustomer_bt;

	@FXML
	private TextField UpdateCustomerBalance_tf;

	@FXML
	private TextField UpdateCustomerLocation_tf;

	@FXML
	private TextField UpdateCustomerMobileNumber_tf;

	@FXML
	private TextField UpdateCustomerName_tf;

	@FXML
	void OKUpdateCustomer_action(ActionEvent event) throws Exception {

		Statement st = Application.getCon().createStatement();
		String[] name = UpdateCustomerName_tf.getText().split(" ");
		try {
			st.executeUpdate("UPDATE Customer SET first_name = '" + name[0] + "', middle_name = '" + name[1]
					+ "', last_name = '" + name[2] + "', mobile_number = '" + UpdateCustomerMobileNumber_tf.getText()
					+ "', location = '" + UpdateCustomerLocation_tf.getText() + "', Balance = "
					+ UpdateCustomerBalance_tf.getText() + " WHERE id_customer = " + customerController
							.getCustomer_table().getSelectionModel().getSelectedItem().get("id_customer").toString());
		} catch (Exception e) {
			Application.error("you entre something wrong");
		}
		customerController.Add_to_Table("");
		((Stage) OKUpdateCustomer_bt.getScene().getWindow()).close();
	}

	public void settext(String firstname, String middleName, String lastName, String mobile, String location,
			String balance) {

		UpdateCustomerName_tf.setText(firstname + " " + middleName + " " + lastName);
		UpdateCustomerMobileNumber_tf.setText(mobile);
		UpdateCustomerLocation_tf.setText(location);
		UpdateCustomerBalance_tf.setText(balance);

	}

}
