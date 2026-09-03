
package sp.gotitas.edu.utils;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import sp.gotitas.edu.repository.AuthRepository;
import sp.gotitas.edu.service.AuthService;
import sp.gotitas.edu.controller.LoginController;

public class SceneManager {


    private final Stage primaryStage;
   
    private final String fxmlPath = "/view/"; 

    // Constructor
    public SceneManager(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    // Métodos
    public void showLoginView() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath + "login-view.fxml"));
        
        loader.setControllerFactory(clazz -> {
            if (clazz == LoginController.class) {
                AuthRepository authRepository = new AuthRepository();
                AuthService authService = new AuthService(authRepository);
                return new LoginController(authService, this);
            }
            try {
                return clazz.getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new RuntimeException("Error al crear el constructor de la clase: " + clazz.getName(), e);
            }
        });

        
        Parent root = loader.load();
        Scene scene = new Scene(root, 600, 400);
        primaryStage.setScene(scene);
        primaryStage.centerOnScreen();
        primaryStage.show();
    }

    
    public void showInfoAlert(String head, String title, String content, AlertType type) {
        Alert alert = new Alert(type);
        alert.initOwner(this.primaryStage);
        alert.setTitle(title);
        alert.setHeaderText(head);
        alert.setContentText(content);
        alert.showAndWait();
    }
}


    


