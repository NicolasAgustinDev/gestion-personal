package com.nicolasgarcia.gestionpersonal.config;
import com.nicolasgarcia.gestionpersonal.entity.Usuario;
import com.nicolasgarcia.gestionpersonal.enums.usuario.Rol;
import com.nicolasgarcia.gestionpersonal.repository.usuario.UsuarioRepository;
import com.nicolasgarcia.gestionpersonal.security.CustomUserDetails;
import com.nicolasgarcia.gestionpersonal.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@org.springframework.boot.test.context.TestConfiguration
public class TestConfiguration {

    @Bean
    public TestAuthHelper testAuthHelper(UsuarioRepository usuarioRepository,
                                         JwtService jwtService,
                                         PasswordEncoder passwordEncoder){
        return new TestAuthHelper  (
                usuarioRepository,
                passwordEncoder,
                jwtService
        );
    }




}
