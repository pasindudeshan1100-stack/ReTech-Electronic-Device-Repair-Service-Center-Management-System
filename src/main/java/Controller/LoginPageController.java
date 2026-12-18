package Controller;

import Scene.SceneManager;
import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginPageController {


    public TextField txtUsername;
    public PasswordField txtPassword;
    public Label lblMessage;

    public void loginOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/MainDashboard.fxml");
    }

    public void clearOnAction(ActionEvent actionEvent) {

    }
}
