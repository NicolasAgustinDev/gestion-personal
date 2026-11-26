package com.nicolasgarcia.gestionpersonal.mapper.employees;
import com.nicolasgarcia.gestionpersonal.dto.employee.EmployeesRequestDTO;
import com.nicolasgarcia.gestionpersonal.entity.Employee;
import com.nicolasgarcia.gestionpersonal.repository.employees.EmployeesRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class EmployeesMapperTest {
    @Mock
    private EmployeesRepository employeesRepository;
    @InjectMocks
    private EmployeesMapper employeesMapper;

    @Test
    void deberiaTransformarUnDTOaEntity() {
        // Crear DTO
        EmployeesRequestDTO dto = new EmployeesRequestDTO();
        dto.setNombre("Juan");
        dto.setApellido("Perez");
        dto.setDni("12345678");
        dto.setTelefono("1122334455");
        dto.setEmail("juan@test.com");
        dto.setCategoriaId(1L);

        Employee employee = employeesMapper.toEntity(dto);
        // Assert: comprobar conversión
        assertEquals("Juan", employee.getNombre());
        assertEquals("Perez", employee.getApellido());

    }


}
