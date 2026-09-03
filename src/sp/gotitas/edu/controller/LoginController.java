
package sp.gotitas.edu.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField; 
import javafx.scene.control.TextField;
import sp.gotitas.edu.dto.request.LoginRequest;
import sp.gotitas.edu.dto.response.LoginResponse;
import sp.gotitas.edu.service.AuthService;
import sp.gotitas.edu.utils.SceneManager;


public class LoginController implements Initializable {

    
    private AuthService authService;
    private SceneManager sceneManager;

    @FXML
    private TextField txtFieldEmail;

    @FXML
    private PasswordField txtFieldPass;

   
    public LoginController() {
    }


    public LoginController(AuthService authService, SceneManager sceneManager) {
        this.authService = authService;
        this.sceneManager = sceneManager;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("TODO LO QUE ESTE ACA, SE EJECUTA CUANDO SE MUESTRA LA VISTA");
    }



    @FXML 
    public void handleLogin() throws Exception {

        if (txtFieldEmail.getText().isEmpty() || txtFieldPass.getText().isEmpty()) {
            sceneManager.showInfoAlert("Campos faltantes", "Revisar información", 
                "Uno o más campos están vacíos", Alert.AlertType.WARNING);
        } else {
  
            try {
                LoginResponse responseService = authService.login(new LoginRequest(txtFieldEmail.getText(), txtFieldPass.getText()));
                
                sceneManager.showInfoAlert("Bienvenido a Gotitas del Saber", "Inicio exitoso", 
                    "Bienvenido: " + responseService.getNombre(), Alert.AlertType.INFORMATION);    
            } catch (RuntimeException e) {
                sceneManager.showInfoAlert("Datos incorrectos", "Revisa tu información", 
                    "Intenta de nuevo. " + e.getMessage(), Alert.AlertType.ERROR);
            }
        }
    }
    
}


