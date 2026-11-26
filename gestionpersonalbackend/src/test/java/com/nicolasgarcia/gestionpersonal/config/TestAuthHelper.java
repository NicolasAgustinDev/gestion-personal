package com.nicolasgarcia.gestionpersonal.config;

import com.nicolasgarcia.gestionpersonal.entity.Usuario;
import com.nicolasgarcia.gestionpersonal.enums.usuario.Rol;
import com.nicolasgarcia.gestionpersonal.repository.usuario.UsuarioRepository;
import com.nicolasgarcia.gestionpersonal.security.CustomUserDetails;
import com.nicolasgarcia.gestionpersonal.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;

public class TestAuthHelper {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public TestAuthHelper (UsuarioRepository usuarioRepository,
                           PasswordEncoder passwordEncoder,
                           JwtService jwtService){
        this.usuarioRepository=usuarioRepository;
        this.passwordEncoder=passwordEncoder;
        this.jwtService=jwtService;
    }
    public String obtenerTokenAdmin() {
        return generarToken("admin.test", Rol.ADMIN);
    }

    public String obtenerTokenEmpleado() {
        return generarToken("empleado.test", Rol.EMPLEADO);
    }

    public String generarToken(String username, Rol rol){
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseGet(() -> {

                    Usuario nuevoUsuario = Usuario.builder()
                            .nombre("Nicolas")
                            .apellido("Garcia")
                            .username(username)
                            .email("nicolasgarcia46@gmail.com")
                            .password(passwordEncoder.encode("123"))
                            .rol(rol)
                            .build();

                    return usuarioRepository.save(nuevoUsuario);
                });
        CustomUserDetails userDetails = new CustomUserDetails(usuario);
        return jwtService.generateToken(userDetails);
    }



}
