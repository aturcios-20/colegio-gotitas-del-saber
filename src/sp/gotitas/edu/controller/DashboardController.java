/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp.gotitas.edu.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.sql.SQLException;



public class DashboardController {

    
    private final DashBoardService dashboardService;
    private final SceneManager sceneManager;


    @FXML private TableView<Estudiante> tvEstudiante; 

  
    @FXML private TableColumn<Estudiante, String> tvColumnIdEstudiante;
    @FXML private TableColumn<Estudiante, String> tvColumnNombreEstudiante;
    @FXML private TableColumn<Estudiante, String> tvColumnApellidoEstudiante;
    @FXML private TableColumn<Estudiante, String> tvColumnCorreo;
    @FXML private TableColumn<Estudiante, String> tvColumnSeccion;
    @FXML private TableColumn<Estudiante, String> tvColumnCurso;
    @FXML private TableColumn<Estudiante, String> tvColumnNombreDocente;
    @FXML private TableColumn<Estudiante, String> tvColumnApellidoDocente;


    public DashboardController(DashBoardService dashboardService, SceneManager sceneManager) {
        this.dashboardService = dashboardService;
        this.sceneManager = sceneManager;
    }


    @FXML
    public void initialize() {
     
        tvColumnIdEstudiante.setCellValueFactory(new PropertyValueFactory<>("idEstudiante"));
        tvColumnNombreEstudiante.setCellValueFactory(new PropertyValueFactory<>("nombreEstudiante"));
        tvColumnApellidoEstudiante.setCellValueFactory(new PropertyValueFactory<>("apellidoEstudiante"));
        tvColumnCorreo.setCellValueFactory(new PropertyValueFactory<>("correo"));
        tvColumnSeccion.setCellValueFactory(new PropertyValueFactory<>("seccion"));
        tvColumnCurso.setCellValueFactory(new PropertyValueFactory<>("curso"));
        tvColumnNombreDocente.setCellValueFactory(new PropertyValueFactory<>("nombreDocente"));
        tvColumnApellidoDocente.setCellValueFactory(new PropertyValueFactory<>("apellidoDocente"));
        
       
    }
}
