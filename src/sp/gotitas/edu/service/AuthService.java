/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp.gotitas.edu.service;

import sp.gotitas.edu.repository.AuthRepository;
import sp.gotitas.edu.dto.request.LoginRequest;
import sp.gotitas.edu.dto.response.LoginResponse;
import org.mindrot.jbcrypt.BCrypt;


public class AuthService {

    private final AuthRepository authRepository;

    public AuthService(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public LoginResponse login(LoginRequest loginRequest) throws Exception {
      
        if (loginRequest == null) {
            throw new RuntimeException("Credenciales vacías.");
        }
        if (loginRequest.getEmail() == null || loginRequest.getPassword() == null || 
            loginRequest.getEmail().trim().isEmpty() || loginRequest.getPassword().trim().isEmpty()) {
            throw new RuntimeException("El correo o la contraseña no pueden estar vacíos.");
        }

  
        LoginResponse response = authRepository.findUserByEmail(loginRequest);
        if (response == null) {
            throw new RuntimeException("Usuario no encontrado.");
        }

       
        String contrasenaHashed = response.getContrasena_hash();
        if (contrasenaHashed == null || contrasenaHashed.isEmpty()) {
            throw new RuntimeException("Contraseña inválida en el sistema.");
        }

        
        if (BCrypt.checkpw(loginRequest.getPassword(), contrasenaHashed)) {
            
            return response; 
        }

        throw new RuntimeException("Contraseña incorrecta.");
    }
}


