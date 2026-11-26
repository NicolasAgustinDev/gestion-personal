package com.nicolasgarcia.gestionpersonal;
import com.nicolasgarcia.gestionpersonal.config.TestAuthHelper;
import com.nicolasgarcia.gestionpersonal.config.TestConfiguration;
import com.nicolasgarcia.gestionpersonal.entity.Categoria;
import com.nicolasgarcia.gestionpersonal.repository.categoria.CategoriaRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import java.math.BigDecimal;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
@Import(TestConfiguration.class)
public class CategoriaControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private CategoriaRepository categoriaRepository;
    @Autowired
    private TestAuthHelper testAuthHelper;

    @Test
    void usuarioConRolEMPLEADOPuedeConsultarCategorias() throws Exception {
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();
        Categoria categoriaGuardada = categoriaRepository.save(categoria);
        String token = testAuthHelper.obtenerTokenEmpleado();

        mockMvc.perform(get("/categoria")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }
    @Test
    void usuarioConRolADMINPuedeConsultarCategorias() throws Exception {
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();
        Categoria categoriaGuardada = categoriaRepository.save(categoria);
        String token = testAuthHelper.obtenerTokenEmpleado();

        mockMvc.perform(get("/categoria")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void usuarioConRolEMPLEADOPuedeConsultarCategoriaPorId() throws Exception {
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();
        Categoria categoriaGuardada = categoriaRepository.save(categoria);
        String token = testAuthHelper.obtenerTokenEmpleado();

        mockMvc.perform(get("/categoria/"+ categoriaGuardada.getId())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void usuarioConRolADMINPuedeConsultarCategoriaPorId() throws Exception {
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();
        Categoria categoriaGuardada = categoriaRepository.save(categoria);
        String token = testAuthHelper.obtenerTokenAdmin();

        mockMvc.perform(get("/categoria/"+ categoriaGuardada.getId())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void usuarioConRolEMPLEADONoPuedeCrearCategoria() throws Exception {
        String token = testAuthHelper.obtenerTokenEmpleado();
        mockMvc.perform(post("/categoria")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "codigo": "CAT-Test",
                            "descripcion": "Categoria de Prueba",
                            "sueldo": "500000"
                        }
                        """)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }

    @Test
    void usuarioConRolADMINPuedeCrearCategoria() throws Exception {
        String token = testAuthHelper.obtenerTokenAdmin();
        mockMvc.perform(post("/categoria")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "codigo": "CAT",
                            "descripcion": "Categoria de Prueba",
                            "sueldo": "500000"
                        }
                        """)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isCreated());
    }
    @Test
    void usuarioConRolEMPLEADONoPuedeEditarCategoria() throws Exception {
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();

        Categoria categoriaGuardada = categoriaRepository.save(categoria);
        String token = testAuthHelper.obtenerTokenEmpleado();
        mockMvc.perform(put("/categoria/"+categoriaGuardada.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "codigo": "CAT",
                            "descripcion": "Categoria de Limpieza",
                            "sueldo": "520000",
                            "estado": true
                        }
                        """)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }
    @Test
    void usuarioConRolADMINPuedeEditarCategoria() throws Exception {
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();

        Categoria categoriaGuardada = categoriaRepository.save(categoria);
        String token = testAuthHelper.obtenerTokenAdmin();
        mockMvc.perform(put("/categoria/"+categoriaGuardada.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "codigo": "CAT",
                            "descripcion": "Categoria de Limpieza",
                            "sueldo": "520000",
                            "estado": true
                        }
                        """)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void usuarioConRolEMPLEADONoPuedeEliminarCategoria() throws Exception {
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();
        Categoria categoriaGuardada = categoriaRepository.save(categoria);
        String token = testAuthHelper.obtenerTokenEmpleado();
        mockMvc.perform(delete("/categoria/" + categoriaGuardada.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }

    @Test
    void usuarioConRolADMINPuedeEliminarCategoria() throws Exception {
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();
        Categoria categoriaGuardada = categoriaRepository.save(categoria);
        String token = testAuthHelper.obtenerTokenAdmin();
        mockMvc.perform(delete("/categoria/" + categoriaGuardada.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
    }




}
