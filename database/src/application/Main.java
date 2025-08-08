package application;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;

import javafx.fxml.FXMLLoader;

public class Main extends Application {
	private Stage stage;
	private Scene scenelogin, scenehome;

	@Override
	public void start(Stage primaryStage) throws IOException {
		this.stage = primaryStage;
		FXMLLoader loader1 = new FXMLLoader(getClass().getResource("login.fxml"));
		Parent root1 = loader1.load();
		loginController sceneloginController = loader1.getController();
		sceneloginController.setMain(this);
		
		

		

		FXMLLoader loader2 = new FXMLLoader(getClass().getResource("Sample.fxml"));
		Parent root2 = loader2.load();
		SampleController scenehomeController = loader2.getController();
		scenehomeController.setMain(this);
		scenelogin = new Scene(root1);
		scenehome = new Scene(root2);


        stage.setScene(scenelogin);
        stage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}

	public void changeScene(String sceneName) {
		switch (sceneName) {
		case "login":
			stage.setScene(scenelogin);
			break;
		case "scenehome":
			stage.setScene(scenehome);
			break;

		}
	}
	private Connection con;

	public Connection getCon() throws ClassNotFoundException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localHost:3306/proj_phase3", "root", "0597390235aa");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return con;
	}

	public void setCon(Connection con) {
		this.con = con;
	}
	public void error(String errorText) throws IOException {
	    FXMLLoader loader = new FXMLLoader(getClass().getResource("error.fxml"));
	    Parent root = loader.load();
	    errorController sceneerrorController = loader.getController();
		
		Stage errorStage = new Stage();
		Scene errorScene = new Scene(root);
		sceneerrorController.error(errorText);
		errorStage.setScene(errorScene);
		errorStage.show();
	}
}
