/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp.gotitas.edu.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import sp.gotitas.edu.config.DataBaseConnection;
import sp.gotitas.edu.dto.request.LoginRequest;
import sp.gotitas.edu.dto.response.LoginResponse;


public class AuthRepository {
    
    private boolean apiStatus = false; 

    public AuthRepository() {
    }

    public LoginResponse findUserByEmail(LoginRequest loginRequest) throws Exception {
       
        // INNER JOIN 
        String sql = "SELECT d.nombre, d.apellido, u.contrasena_hash "
                   + "FROM usuarios u "
                   + "INNER JOIN docentes d ON d.id_docente = u.id_docente "
                   + "WHERE d.email = ?"; 

        try (Connection conn = DataBaseConnection.SQLConnection();
             PreparedStatement pstm = conn.prepareStatement(sql)) {
            
            pstm.setString(1, loginRequest.getEmail());
            
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    return new LoginResponse(
                        rs.getString("nombre"), 
                        rs.getString("apellido"), 
                        rs.getString("contrasena_hash")
                    );
                }
            }
        } catch (Exception e) {
            System.err.println("Error al encontrar el EMAIL: " + e.getMessage());
            throw e; 
        }
        return null;
    }
}








