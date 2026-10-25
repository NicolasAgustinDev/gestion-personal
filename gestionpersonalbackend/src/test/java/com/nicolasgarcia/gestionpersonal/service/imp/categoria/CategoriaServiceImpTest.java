package com.nicolasgarcia.gestionpersonal.service.imp.categoria;
import com.nicolasgarcia.gestionpersonal.dto.categoria.CategoriaRequestDTO;
import com.nicolasgarcia.gestionpersonal.dto.categoria.CategoriaResponseDTO;
import com.nicolasgarcia.gestionpersonal.dto.categoria.CategoriaUpdateDTO;
import com.nicolasgarcia.gestionpersonal.entity.Categoria;
import com.nicolasgarcia.gestionpersonal.exception.ResourceNotFoundExcepcion;
import com.nicolasgarcia.gestionpersonal.mapper.categoria.CategoriaMapper;
import com.nicolasgarcia.gestionpersonal.repository.categoria.CategoriaRepository;
import com.nicolasgarcia.gestionpersonal.repository.employees.EmployeesRepository;
import com.nicolasgarcia.gestionpersonal.service.reportes.categoria.ReporteCategoriaService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class CategoriaServiceImpTest {
    @Mock
    private CategoriaRepository categoriaRepository;

    @Mock
    private EmployeesRepository employeesRepository;

    @Mock
    private CategoriaMapper categoriaMapper;

    @Mock
    private ReporteCategoriaService reporteCategoriaService;

    @InjectMocks
    private CategoriaServiceImp categoriaService;

    Long id = 1L;

    CategoriaRequestDTO requestDTO = CategoriaRequestDTO.builder()
            .codigo("OFM")
            .descripcion("Oficial Multiple")
            .sueldo(BigDecimal.valueOf(100))
            .build();

    CategoriaUpdateDTO updateDTO = CategoriaUpdateDTO.builder()
            .codigo("OFM")
            .descripcion("Oficial Multiple")
            .sueldo(BigDecimal.valueOf(100))
            .estado(true)
            .build();

    Categoria categoria = Categoria.builder()
            .codigo("OFM")
            .descripcion("Oficial")
            .sueldo(BigDecimal.valueOf(100))
            .build();

    CategoriaResponseDTO responseDTO = CategoriaResponseDTO.builder()
            .codigo("OF")
            .descripcion("Oficial")
            .sueldo(BigDecimal.valueOf(100))
            .estado(true)
            .cantidadEmpleados(1L)
            .build();

    @Test
    void deberiaObtenerTodosLasCategorias() {
        // Arrange: preparamos los objetos simulados
        Categoria categoria = mock(Categoria.class);

        CategoriaResponseDTO dto = new CategoriaResponseDTO();

        when(categoriaRepository.findAll())
                .thenReturn(List.of(categoria));
        when(categoriaMapper.toDTO(categoria))
                .thenReturn(dto);
        when(employeesRepository.countByCategoria(categoria))
                .thenReturn(5L);
        // Act: ejecutamos el método del servicio
        List<CategoriaResponseDTO> resultado = categoriaService.getAll();

        // Assert: verificamos el resultado
        assertEquals(1, resultado.size());
        assertEquals(dto, resultado.get(0));
        assertEquals(5L, resultado.get(0).getCantidadEmpleados());
        // Verify: verificamos las llamadas
        verify(categoriaRepository).findAll();
        verify(categoriaMapper).toDTO(categoria);
        verify(employeesRepository).countByCategoria(categoria);
    }

    @Test
    void deberiaObtenerUnaCategoriaPorId() {
        Categoria categoria = mock(Categoria.class);
        CategoriaResponseDTO dto = mock(CategoriaResponseDTO.class);

        when(categoriaRepository.findById(id))
                .thenReturn(Optional.of(categoria));
        when(categoriaMapper.toDTO(categoria))
                .thenReturn(dto);

        // Act: ejecutamos el método del servicio
        CategoriaResponseDTO resultado = categoriaService.getById(id);

        // Assert: verificamos el resultado
        assertEquals(dto, resultado);
        // Verify: verificamos las llamadas
        verify(categoriaRepository).findById(id);
        verify(categoriaMapper).toDTO(categoria);
    }
    @Test
    void deberiaCrarUnEmpleado(){
        when(categoriaMapper.toEntity(requestDTO))
                .thenReturn(categoria);
        when(categoriaRepository.save(categoria))
                .thenReturn(categoria);
        when(categoriaMapper.toDTO(categoria))
                .thenReturn(responseDTO);
        // Act: ejecutamos el método del servicio
        CategoriaResponseDTO resultado = categoriaService.create(requestDTO);

        // Assert: verificamos el resultado
        assertEquals(responseDTO, resultado);
        // Verify: verificamos las llamadas
        verify(categoriaRepository).save(categoria);
        verify(categoriaMapper).toDTO(categoria);
    }
    @Test
    void deberiaEditarUnaCategoria(){
        when(categoriaRepository.findById(id))
                .thenReturn(Optional.of(categoria));
        when(categoriaMapper.updateEntity(updateDTO,categoria))
                .thenReturn(categoria);
        when(categoriaRepository.save(categoria))
                .thenReturn(categoria);
        when(categoriaMapper.toDTO(categoria))
                .thenReturn(responseDTO);

        // Act: ejecutamos el método del servicio
        CategoriaResponseDTO resultado = categoriaService.update(id,updateDTO);
        // Assert: verificamos el resultado
        assertEquals(responseDTO, resultado);
        // Verify: verificamos las llamadas
        verify(categoriaRepository).findById(id);
        verify(categoriaRepository).save(categoria);
        verify(categoriaMapper).toDTO(categoria);

    }
    @Test
    void deberiaLanzarExcepcionCuandoCategoriaNoExiste(){
        // Arrange: preparamos los objetos simulados

        when(categoriaRepository.findById(id))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundExcepcion.class,
                () -> categoriaService.getById(id)
        );

        verify(categoriaRepository).findById(id);

        verifyNoInteractions(categoriaMapper);
    }
    @Test
    void deberiaEliminarUnaCategoria(){
        Categoria categoria = mock(Categoria.class);

        when(categoriaRepository.findById(id))
                .thenReturn(Optional.of(categoria));

        // Act: ejecutamos el método del servicio
        categoriaService.delete(id);

        // Verify: verificamos las llamadas
        verify(categoriaRepository).findById(id);
        verify(categoriaRepository).delete(categoria);
    }

}
