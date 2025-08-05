package application;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {
	@FXML
	private TextField usernameField;
	@FXML
	private PasswordField passwordField;
	@FXML
	private Label messageLabel;

	@FXML
	public void handleLoginButtonAction () {
		String username = usernameField.getText();
		String password = passwordField.getText();

		//if ("admin".equals(username) && ("adm481".equals(password))) {
		try {		
		if (UserDAO.validateUser(username, password)) {	

				FXMLLoader fxmlloader = new FXMLLoader(getClass().getResource("todo.fxml"));
				Parent root = fxmlloader.load();
				Stage stage = (Stage) usernameField.getScene().getWindow();
				stage.setScene(new Scene(root));		

		} else {
			messageLabel.setText("Invalid username or password");
		}
		
	} 	catch (Exception e) {
		e.printStackTrace();
	}

	}
}
