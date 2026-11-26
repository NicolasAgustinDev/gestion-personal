package com.nicolasgarcia.gestionpersonal;
import com.nicolasgarcia.gestionpersonal.config.TestAuthHelper;
import com.nicolasgarcia.gestionpersonal.config.TestConfiguration;
import com.nicolasgarcia.gestionpersonal.entity.Categoria;
import com.nicolasgarcia.gestionpersonal.entity.Employee;
import com.nicolasgarcia.gestionpersonal.repository.categoria.CategoriaRepository;
import com.nicolasgarcia.gestionpersonal.repository.employees.EmployeesRepository;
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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
@Import(TestConfiguration.class)
public class EmployeesControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private CategoriaRepository categoriaRepository;
    @Autowired
    private EmployeesRepository employeesRepository;
    @Autowired
    private TestAuthHelper testAuthHelper;


    @Test
    void usuarioConRolEMPLEADOPuedeConsultarEmpleados() throws Exception {
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();
        Employee employee= Employee.builder()
                .nombre("Juan")
                .apellido("Perez")
                .dni("12345678")
                .telefono("1122334455")
                .email("juan15@gmail.com")
                .categoria(categoria)
                .build();

        Employee employeeGuardado = employeesRepository.save(employee);
        Categoria categoriaGuardada = categoriaRepository.save(categoria);
        String token = testAuthHelper.obtenerTokenEmpleado();

        mockMvc.perform(get("/employees")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }
    @Test
    void usuarioADMINPuedeConsultarEmpleados() throws Exception {
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();
        Employee employee= Employee.builder()
                .nombre("Juan")
                .apellido("Perez")
                .dni("12345678")
                .telefono("1122334455")
                .email("juan15@gmail.com")
                .categoria(categoria)
                .build();

        Employee employeeGuardado = employeesRepository.save(employee);
        Categoria categoriaGuardada = categoriaRepository.save(categoria);

        String token = testAuthHelper.obtenerTokenAdmin();

        mockMvc.perform(get("/employees")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void usuarioConRolEMPLEADOPuedeConsultarEmpleadoPorId() throws Exception {
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();
        Employee employee= Employee.builder()
                .nombre("Juan")
                .apellido("Perez")
                .dni("12345678")
                .telefono("1122334455")
                .email("juan15@gmail.com")
                .categoria(categoria)
                .build();

        Employee employeeGuardado = employeesRepository.save(employee);
        Categoria categoriaGuardada = categoriaRepository.save(categoria);
        String token = testAuthHelper.obtenerTokenEmpleado();
        mockMvc.perform(get("/employees/"+ employeeGuardado.getId())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void usuarioConRolADMINPuedeConsultarEmpleadoPorId() throws Exception {
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();
        Employee employee= Employee.builder()
                .nombre("Juan")
                .apellido("Perez")
                .dni("12345678")
                .telefono("1122334455")
                .email("juan15@gmail.com")
                .categoria(categoria)
                .build();

        Employee employeeGuardado = employeesRepository.save(employee);
        Categoria categoriaGuardada = categoriaRepository.save(categoria);
        String token = testAuthHelper.obtenerTokenAdmin();
        mockMvc.perform(get("/employees/"+ employeeGuardado.getId())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void usuarioConRolEMPLEADONoPuedeCrearEmpleado() throws Exception {
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();

        Categoria categoriaGuardada = categoriaRepository.save(categoria);

        String token = testAuthHelper.obtenerTokenEmpleado();


        // 5. Realizar petición HTTP con el JWT
        mockMvc.perform(post("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "nombre": "Juan",
                            "apellido": "Perez",
                            "dni": "12345678",
                            "telefono": "1122334455",
                            "email": "juan50@gmail.com",
                            "categoriaId": %d
                        }
                        """.formatted(categoriaGuardada.getId()))
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }

    @Test
    void usuarioConRolADMINPuedeCrearEmpleado() throws Exception {
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();

        Categoria categoriaGuardada = categoriaRepository.save(categoria);

        String token = testAuthHelper.obtenerTokenAdmin();


        // 5. Realizar petición HTTP con el JWT
        mockMvc.perform(post("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "nombre": "Juan",
                            "apellido": "Perez",
                            "dni": "12345678",
                            "telefono": "1122334455",
                            "email": "juan50@gmail.com",
                            "categoriaId": %d
                        }
                        """.formatted(categoriaGuardada.getId()))
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isCreated());
    }

    @Test
    void usuarioConRolEMPLEADONoPuedeModificarEmpleado() throws Exception{
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();
        Employee employee= Employee.builder()
                .nombre("Juan")
                .apellido("Perez")
                .dni("12345678")
                .telefono("1122334455")
                .email("juan15@gmail.com")
                .categoria(categoria)
                .build();

        Employee employeeGuardado = employeesRepository.save(employee);
        Categoria categoriaGuardada = categoriaRepository.save(categoria);
        String token = testAuthHelper.obtenerTokenEmpleado();

        mockMvc.perform(put("/employees/"+ employeeGuardado.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "nombre": "Jose",
                            "apellido": "Diaz",
                            "dni": "12345600",
                            "telefono": "1122334400",
                            "email": "josediazgenius@gmail.com",
                            "estado": true,
                            "fechaingreso": "2025-12-29",
                            "categoriaId": %d
                        }
                        """.formatted(categoriaGuardada.getId()))
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }

    @Test
    void usuarioConRolADMINPuedeModificarEmpleado() throws Exception{
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();
        Employee employee= Employee.builder()
                .nombre("Juan")
                .apellido("Perez")
                .dni("12345678")
                .telefono("1122334455")
                .email("juan15@gmail.com")
                .categoria(categoria)
                .build();

        Employee employeeGuardado = employeesRepository.save(employee);
        Categoria categoriaGuardada = categoriaRepository.save(categoria);
        String token = testAuthHelper.obtenerTokenAdmin();

        mockMvc.perform(put("/employees/"+ employeeGuardado.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "nombre": "Jose",
                            "apellido": "Diaz",
                            "dni": "12345600",
                            "telefono": "1122334400",
                            "email": "josediazgenius@gmail.com",
                            "estado": true,
                            "fechaingreso": "2025-12-29",
                            "categoriaId": %d
                        }
                        """.formatted(categoriaGuardada.getId()))
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void usuarioConRolEMPLEADONoPuedeEliminarEmpleado() throws Exception {
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();
        Employee employee= Employee.builder()
                .nombre("Juan")
                .apellido("Perez")
                .dni("12345678")
                .telefono("1122334455")
                .email("juan15@gmail.com")
                .categoria(categoria)
                .build();

        Employee employeeGuardado = employeesRepository.save(employee);
        Categoria categoriaGuardada = categoriaRepository.save(categoria);
        String token = testAuthHelper.obtenerTokenEmpleado();
        mockMvc.perform(delete("/employees/"+ employeeGuardado.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }

    @Test
    void usuarioConRolADMINPuedeEliminarEmpleado() throws Exception {
        Categoria categoria = Categoria.builder()
                .codigo("CAT-TEST")
                .descripcion("Categoria de prueba")
                .sueldo(new BigDecimal("500000"))
                .build();
        Employee employee= Employee.builder()
                .nombre("Juan")
                .apellido("Perez")
                .dni("12345678")
                .telefono("1122334455")
                .email("juan15@gmail.com")
                .categoria(categoria)
                .build();

        Employee employeeGuardado = employeesRepository.save(employee);
        Categoria categoriaGuardada = categoriaRepository.save(categoria);
        String token = testAuthHelper.obtenerTokenAdmin();
        mockMvc.perform(delete("/employees/"+ employeeGuardado.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());


    }
}
