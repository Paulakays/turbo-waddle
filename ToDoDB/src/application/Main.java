package application;


import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class Main extends Application {

	@Override
	public void start(Stage primaryStage) throws IOException {
		FXMLLoader loader = new FXMLLoader(Main.class.getResource("login.fxml"));
		Parent root = loader.load();
		primaryStage.setTitle("Daily Planner");
		Image image = new Image("application/images/Logo.png");
		primaryStage.getIcons().add(image);
		primaryStage.setScene(new Scene(root));
		primaryStage.show();		

	}


	public static void main(String[] args) {
		launch(args);
	}
	

}
