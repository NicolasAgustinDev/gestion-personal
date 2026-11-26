package com.nicolasgarcia.gestionpersonal;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nicolasgarcia.gestionpersonal.config.TestConfiguration;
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
import org.springframework.test.web.servlet.MvcResult;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
@Import(TestConfiguration.class)

public class AuthControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void usuarioPuedeRegistrarse() throws Exception {

        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "nombre": "Juan",
                            "apellido": "Perez",
                            "username": "juan.test",
                            "email": "juan@test.com",
                            "password": "Reddragon420$"
                        }
                        """))
                .andExpect(status().isOk());

        Usuario usuario = usuarioRepository.findByUsername("juan.test")
                .orElseThrow();

        assertEquals(Rol.EMPLEADO, usuario.getRol());
    }
    @Test
    void usuarioNoPuedeIniciarSesion()throws Exception {
        Usuario usuario = Usuario.builder()
                .nombre("Nicolas Agustin")
                .apellido("Garcia")
                .username("nico99")
                .email("nicolasagustingarcia46@gmail.com")
                .password(passwordEncoder.encode("Reddragon420$"))
                .rol(Rol.ADMIN)
                .build();
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "username": "nico99",
                            "password": "Reddragon420"
                        }
                        """))
                .andExpect(status().isUnauthorized());
    }
    @Test
    void usuarioPuedeIniciarSesion()throws Exception {
        Usuario usuario = Usuario.builder()
                .nombre("Nicolas Agustin")
                .apellido("Garcia")
                .username("nico99")
                .email("nicolasagustingarcia46@gmail.com")
                .password(passwordEncoder.encode("Reddragon420$"))
                .rol(Rol.ADMIN)
                .build();
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "username": "nico99",
                            "password": "Reddragon420$"
                        }
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.nombre").exists())
                .andExpect(jsonPath("$.rol").exists())
                .andExpect(jsonPath("$.token").exists())
                .andExpect(jsonPath("$.tokenRefresh").exists());
    }
    @Test
    void usuarioPuedeRenovarSusTokens()throws Exception {
        Usuario usuario = Usuario.builder()
                .nombre("Nicolas Agustin")
                .apellido("Garcia")
                .username("nico99")
                .email("nicolasagustingarcia46@gmail.com")
                .password(passwordEncoder.encode("Reddragon420$"))
                .rol(Rol.ADMIN)
                .build();
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        // Iniciamos sesión
        MvcResult loginResult = mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "username": "nico99",
                            "password": "Reddragon420$"
                        }
                        """))
                .andExpect(status().isOk())
                .andReturn();
        // Obtenemos el refresh token de la respuesta
        String loginResponse = loginResult.getResponse().getContentAsString();
        String refreshToken = objectMapper.readTree(loginResponse)
                .get("tokenRefresh").asText();

        // Solicitamos renovar los tokens
        mockMvc.perform(post("/auth/refresh")
                        .header("Authorization", "Bearer " + refreshToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accessToken").exists())
                .andExpect(jsonPath("$.refreshToken").exists());
    }
    @Test
    void usuarioPuedeCerrarSesion() throws Exception {
        Usuario usuario = Usuario.builder()
                .nombre("Nicolas Agustin")
                .apellido("Garcia")
                .username("nico99")
                .email("nicolasagustingarcia46@gmail.com")
                .password(passwordEncoder.encode("Reddragon420$"))
                .rol(Rol.ADMIN)
                .build();
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        // Iniciamos sesión
        MvcResult loginResult = mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "username": "nico99",
                            "password": "Reddragon420$"
                        }
                        """))
                .andExpect(status().isOk())
                .andReturn();
        // Obtenemos el refresh token de la respuesta
        String loginResponse = loginResult.getResponse().getContentAsString();
        String refreshToken = objectMapper.readTree(loginResponse)
                .get("tokenRefresh").asText();

        // Solicitamos renovar los tokens
        mockMvc.perform(post("/auth/logout")
                        .header("Authorization", "Bearer " + refreshToken))
                .andExpect(status().isNoContent());
    }
}
