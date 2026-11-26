package com.nicolasgarcia.gestionpersonal;
import com.nicolasgarcia.gestionpersonal.config.TestAuthHelper;
import com.nicolasgarcia.gestionpersonal.config.TestConfiguration;
import com.nicolasgarcia.gestionpersonal.dto.usuario.UsuarioResponseDTO;
import com.nicolasgarcia.gestionpersonal.entity.Categoria;
import com.nicolasgarcia.gestionpersonal.entity.Employee;
import com.nicolasgarcia.gestionpersonal.entity.Usuario;
import com.nicolasgarcia.gestionpersonal.enums.usuario.Rol;
import com.nicolasgarcia.gestionpersonal.repository.usuario.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
@Import(TestConfiguration.class)
public class UsuarioControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private TestAuthHelper testAuthHelper;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    void usuarioConRolEMPLEADOPuedeConsultarUsuarios() throws Exception {
        String token = testAuthHelper.obtenerTokenEmpleado();

        mockMvc.perform(get("/usuario")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }

    @Test
    void usuarioConRolADMINPuedeConsultarUsuarios() throws Exception {
        String token = testAuthHelper.obtenerTokenAdmin();

        mockMvc.perform(get("/usuario")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void usuarioConRolEMPLEADONoPuedeConsultarUsuarioPorId() throws Exception {
        Usuario usuario= Usuario.builder()
                .nombre("Erica")
                .apellido("Diaz")
                .username("holasoy20")
                .email("holasoy20@gmail.com")
                .password(passwordEncoder.encode("1234567"))
                .rol(Rol.ADMIN)
                .build();
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        String token = testAuthHelper.obtenerTokenEmpleado();

        mockMvc.perform(get("/usuario/" + usuarioGuardado.getId())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }

    @Test
    void usuarioConRolADMINPuedeConsultarUsuarioPorId() throws Exception {
        Usuario usuario= Usuario.builder()
                .nombre("Erica")
                .apellido("Diaz")
                .username("holasoy20")
                .email("holasoy20@gmail.com")
                .password(passwordEncoder.encode("1234567"))
                .rol(Rol.ADMIN)
                .build();
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        String token = testAuthHelper.obtenerTokenAdmin();

        mockMvc.perform(get("/usuario/" + usuarioGuardado.getId())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }
    @Test
    void usuarioConRolEMPLEADONoPuedeConsultarUsuarioMe() throws Exception {
        String token = testAuthHelper.obtenerTokenEmpleado();
        mockMvc.perform(get("/usuario/me")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("empleado.test"));
    }
    @Test
    void usuarioConRolADMINPuedeConsultarUsuarioMe() throws Exception {
        String token = testAuthHelper.obtenerTokenAdmin();
        mockMvc.perform(get("/usuario/me")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("admin.test"));
    }

    @Test
    void usuarioConRolEMPLEADONoPuedeEditarUsuario() throws Exception {
        Usuario usuario= Usuario.builder()
                .nombre("Erica")
                .apellido("Diaz")
                .username("holasoy20")
                .email("holasoy20@gmail.com")
                .password(passwordEncoder.encode("1234567"))
                .rol(Rol.ADMIN)
                .build();
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        String token = testAuthHelper.obtenerTokenEmpleado();

        mockMvc.perform(put("/usuario/" + usuarioGuardado.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }
    @Test
    void usuarioConRolADMINPuedeEditarUsuario() throws Exception {
        Usuario usuario= Usuario.builder()
                .nombre("Erica")
                .apellido("Diaz")
                .username("holasoy20")
                .email("holasoy20@gmail.com")
                .password(passwordEncoder.encode("1234567"))
                .rol(Rol.ADMIN)
                .build();
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        String token = testAuthHelper.obtenerTokenAdmin();

        mockMvc.perform(put("/usuario/" + usuarioGuardado.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                        "nombre":"jose",
                        "apellido":"diaz",
                        "username":"jose80",
                        "email":"jose123@gmail.com",
                        "rol":"ADMIN",
                        "estado":true
                        }
                        """)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }
    @Test
    void usuarioConRolEMPLEADOPuedeEditarUsuarioMe() throws Exception {
        String token = testAuthHelper.obtenerTokenEmpleado();
        mockMvc.perform(put("/usuario/me")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                         {
                         "nombre":"jose",
                         "apellido":"diaz",
                         "username":"josegenius90",
                         "email":"josediaz90@gmail.com"
                         }
                         """)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("josegenius90"));
    }
    @Test
    void usuarioConRolADMINPuedeEditarUsuarioMe() throws Exception {
        String token = testAuthHelper.obtenerTokenAdmin();
        mockMvc.perform(put("/usuario/me")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                         {
                         "nombre":"jose",
                         "apellido":"diaz",
                         "username":"josegenius90",
                         "email":"josediaz90@gmail.com"
                         }
                         """)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("josegenius90"))
                .andExpect(jsonPath("$.nombre").value("jose"))
                .andExpect(jsonPath("$.email").value("josediaz90@gmail.com"))
                .andExpect(jsonPath("$.apellido").value("diaz"));
    }

    @Test
    void usuarioConRolEMPLEADONoPuedeEliminarUsuario() throws Exception {
        Usuario usuario= Usuario.builder()
                .nombre("Erica")
                .apellido("Diaz")
                .username("holasoy20")
                .email("holasoy20@gmail.com")
                .password(passwordEncoder.encode("1234567"))
                .rol(Rol.ADMIN)
                .build();
        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        String token = testAuthHelper.obtenerTokenEmpleado();
        mockMvc.perform(delete("/usuario/"+ usuarioGuardado.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }
    @Test
    void usuarioConRolADMINPuedeEliminarUsuario() throws Exception {
        Usuario usuario= Usuario.builder()
                .nombre("Erica")
                .apellido("Diaz")
                .username("holasoy20")
                .email("holasoy20@gmail.com")
                .password(passwordEncoder.encode("1234567"))
                .rol(Rol.ADMIN)
                .build();
        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        String token = testAuthHelper.obtenerTokenAdmin();
        mockMvc.perform(delete("/usuario/"+ usuarioGuardado.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
    }

}
