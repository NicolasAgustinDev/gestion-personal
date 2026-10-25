package com.nicolasgarcia.gestionpersonal.service.imp.employees;
import com.nicolasgarcia.gestionpersonal.dto.employee.EmployeesRequestDTO;
import com.nicolasgarcia.gestionpersonal.dto.employee.EmployeesResponseDTO;
import com.nicolasgarcia.gestionpersonal.dto.employee.EmployeesUpdateDTO;
import com.nicolasgarcia.gestionpersonal.entity.Employee;
import com.nicolasgarcia.gestionpersonal.exception.ResourceNotFoundExcepcion;
import com.nicolasgarcia.gestionpersonal.mapper.employees.EmployeesMapper;
import com.nicolasgarcia.gestionpersonal.repository.employees.EmployeesRepository;
import com.nicolasgarcia.gestionpersonal.service.employees.EmployeeService;
import com.nicolasgarcia.gestionpersonal.service.imp.EmployeeServiceImp;
import com.nicolasgarcia.gestionpersonal.service.reportes.employees.ReporteEmployeesService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceImpTest {
    @Mock
    private EmployeesRepository employeesRepository;

    @Mock
    private EmployeesMapper employeesMapper;

    @Mock
    private ReporteEmployeesService reporteEmployeesService;

    @InjectMocks
    private EmployeeServiceImp employeeService;

    @Test
    void deberiaObtenerTodosLosEmpleados() {
        // Arrange: preparamos los objetos simulados
        Employee empleado = mock(Employee.class);

        EmployeesResponseDTO dto =
                mock(EmployeesResponseDTO.class);

        when(employeesRepository.findAll())
                .thenReturn(List.of(empleado));
        when(employeesMapper.toDTO(empleado))
                .thenReturn(dto);

        // Act: ejecutamos el método del servicio
        List<EmployeesResponseDTO> resultado = employeeService.getAll();

        // Assert: verificamos el resultado
        assertEquals(1, resultado.size());
        assertEquals(dto, resultado.get(0));
        // Verify: verificamos las llamadas
        verify(employeesRepository).findAll();
        verify(employeesMapper).toDTO(empleado);
    }

    @Test
    void deberiaObtenerEmpleadoPorId(){
        // Arrange: preparamos los objetos simulados
        Long id = 1L;

        Employee empleado = mock(Employee.class);

        EmployeesResponseDTO dto =
                mock(EmployeesResponseDTO.class);

        when(employeesRepository.findById(id))
                .thenReturn(Optional.of(empleado));
        when(employeesMapper.toDTO(empleado))
                .thenReturn(dto);

        // Act: ejecutamos el método del servicio
        EmployeesResponseDTO resultado = employeeService.getById(id);

        // Assert: verificamos el resultado
        assertEquals(dto, resultado);
        // Verify: verificamos las llamadas
        verify(employeesRepository).findById(id);
        verify(employeesMapper).toDTO(empleado);
    }
    @Test
    void deberiaLanzarExcepcionCuandoEmpleadoNoExiste(){
        // Arrange: preparamos los objetos simulados
        Long id = 99L;

        when(employeesRepository.findById(id))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundExcepcion.class,
                () -> employeeService.getById(id)
        );

        verify(employeesRepository).findById(id);

        verifyNoInteractions(employeesMapper);
    }

    @Test
    void deberiaObtenerTodosLosEmpleadosDeUnaCategoria(){
        // Arrange: preparamos los objetos simulados
        Long id = 2L;

        Employee empleado = mock(Employee.class);

        EmployeesResponseDTO dto =
                mock(EmployeesResponseDTO.class);

        when(employeesRepository.findByCategoriaId(id))
                .thenReturn(List.of(empleado));
        when(employeesMapper.toDTO(empleado))
                .thenReturn(dto);

        // Act: ejecutamos el método del servicio
        List<EmployeesResponseDTO> resultado = employeeService.getAllCategoria(id);

        // Assert: verificamos el resultado
        assertEquals(1, resultado.size());
        assertEquals(dto, resultado.get(0));
        // Verify: verificamos las llamadas
        verify(employeesRepository).findByCategoriaId(id);
        verify(employeesMapper).toDTO(empleado);
    }

    @Test
    void deberiaCrarUnEmpleado(){
        EmployeesRequestDTO requestDTO = EmployeesRequestDTO.builder()
                .nombre("Nicolas")
                .apellido("Garcia")
                .dni("42089517")
                .telefono("1167239045")
                .email("NicolasGarcia46@gmail.com")
                .categoriaId(2L)
                .build();

        Employee empleado = Employee.builder()
                .nombre("Nicolas")
                .apellido("Garcia")
                .dni("42089517")
                .telefono("1167239045")
                .email("NicolasGarcia46@gmail.com")
                //.categoria()
                .build();

        EmployeesResponseDTO responseDTO = EmployeesResponseDTO.builder()
                .nombre("Nicolas")
                .apellido("Garcia")
                .dni("42089517")
                .sueldo(BigDecimal.valueOf(9))
                .telefono("1167239045")
                .email("NicolasGarcia46@gmail.com")
                .categoriaId(2L)
                .estado(true)
                .fechaingreso(LocalDate.now())
                .build();

        when(employeesMapper.toEntity(requestDTO))
                .thenReturn(empleado);
        when(employeesRepository.save(empleado))
                .thenReturn(empleado);
        when(employeesMapper.toDTO(empleado))
                .thenReturn(responseDTO);
        // Act: ejecutamos el método del servicio
        EmployeesResponseDTO resultado = employeeService.create(requestDTO);

        // Assert: verificamos el resultado
        assertEquals(responseDTO, resultado);
        // Verify: verificamos las llamadas
        verify(employeesRepository).save(empleado);
        verify(employeesMapper).toDTO(empleado);
    }
    @Test
    void deberiaLanzarexcepcionSiYaExisteUnRecursoExistente(){

    }
    @Test
    void deberiaEliminarUnEmpleado(){
        Long id = 1L;
        Employee empleado = mock(Employee.class);

        when(employeesRepository.findById(id))
                .thenReturn(Optional.of(empleado));

        // Act: ejecutamos el método del servicio
        employeeService.delete(id);

        // Verify: verificamos las llamadas
        verify(employeesRepository).findById(id);
        verify(employeesRepository).delete(empleado);
    }
    @Test void deberiaModificarUnEmpleado(){
        Long id = 1L;

        EmployeesUpdateDTO updateDTO = EmployeesUpdateDTO.builder()
                .nombre("Nicolas")
                .apellido("Garcia")
                .dni("42089517")
                .telefono("1167239045")
                .email("NicolasGarcia46@gmail.com")
                .estado(true)
                .categoriaId(2L)
                .fechaingreso(LocalDate.now())
                .build();

        Employee empleado = Employee.builder()
                .nombre("Ramon")
                .apellido("Gimenez")
                .dni("42089517")
                .telefono("1167239045")
                .email("NicolasGarcia46@gmail.com")
                //.categoria()
                .build();


        EmployeesResponseDTO responseDTO = EmployeesResponseDTO.builder()
                .nombre("Nicolas")
                .apellido("Garcia")
                .dni("42089517")
                .telefono("1167239045")
                .email("NicolasGarcia46@gmail.com")
                .sueldo(BigDecimal.valueOf(1))
                .estado(true)
                .categoriaId(2L)
                .fechaingreso(LocalDate.now())
                .build();

        when(employeesRepository.findById(id))
                .thenReturn(Optional.of(empleado));
        when(employeesMapper.updateEmployee(updateDTO,empleado))
                .thenReturn(empleado);
        when(employeesRepository.save(empleado))
                .thenReturn(empleado);
        when(employeesMapper.toDTO(empleado))
                .thenReturn(responseDTO);

        // Act: ejecutamos el método del servicio
        EmployeesResponseDTO resultado = employeeService.update(id,updateDTO);

        // Assert: verificamos el resultado
        assertEquals(responseDTO, resultado);
        // Verify: verificamos las llamadas
        verify(employeesRepository).findById(id);
        verify(employeesRepository).save(empleado);
        verify(employeesMapper).toDTO(empleado);
    }
}
