package application;

import javafx.fxml.FXML;

import javafx.scene.control.Button;

import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

public class SearchCustomerController {
	 private Main Application;
	    private CustomerController customerController; 

	    public void setMain(Main Application, CustomerController customerController) {
	        this.Application = Application;
	        this.customerController = customerController;
	    }
	@FXML
	private TextField SearchCistomerID_tf;
	@FXML
	private Button OKsearchCustomer_bt;

	
	@FXML
	public void OKsearchitem_action(ActionEvent event) throws Exception {
		
		customerController.Add_to_Table("WHERE id_customer =" + SearchCistomerID_tf.getText());
		
		 ( (Stage)  OKsearchCustomer_bt.getScene().getWindow()).close();
	}
}
