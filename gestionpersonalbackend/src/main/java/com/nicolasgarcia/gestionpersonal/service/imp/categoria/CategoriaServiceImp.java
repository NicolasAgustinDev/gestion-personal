package com.nicolasgarcia.gestionpersonal.service.imp.categoria;
import com.nicolasgarcia.gestionpersonal.dto.categoria.CategoriaReporteDTO;
import com.nicolasgarcia.gestionpersonal.dto.categoria.CategoriaRequestDTO;
import com.nicolasgarcia.gestionpersonal.dto.categoria.CategoriaResponseDTO;
import com.nicolasgarcia.gestionpersonal.dto.categoria.CategoriaUpdateDTO;
import com.nicolasgarcia.gestionpersonal.entity.Categoria;
import com.nicolasgarcia.gestionpersonal.exception.ResourceAlreadyExistsException;
import com.nicolasgarcia.gestionpersonal.exception.ResourceNotFoundExcepcion;
import com.nicolasgarcia.gestionpersonal.mapper.categoria.CategoriaMapper;
import com.nicolasgarcia.gestionpersonal.repository.categoria.CategoriaRepository;
import com.nicolasgarcia.gestionpersonal.repository.employees.EmployeesRepository;
import com.nicolasgarcia.gestionpersonal.service.categoria.CategoriaService;
import com.nicolasgarcia.gestionpersonal.service.reportes.categoria.ReporteCategoriaService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@Service
public class CategoriaServiceImp implements CategoriaService {
    private final CategoriaRepository categoriaRepository;
    private final EmployeesRepository employeesRepository;
    private final CategoriaMapper categoriaMapper;
    private final ReporteCategoriaService reporteService;

    public CategoriaServiceImp(CategoriaRepository categoriaRepository,
                               CategoriaMapper categoriaMapper,EmployeesRepository employeesRepository,
                               ReporteCategoriaService reporteService){
        this.categoriaRepository=categoriaRepository;
        this.employeesRepository=employeesRepository;
        this.categoriaMapper=categoriaMapper;
        this.reporteService=reporteService;
    }
    // ============================
    // GET ALL
    // ============================
    @Override
    public List<CategoriaResponseDTO> getAll(){
        List<Categoria> categoriaList = categoriaRepository.findAll();
        return categoriaList.stream()
                .map(categoria -> {
                    CategoriaResponseDTO dto = categoriaMapper.toDTO(categoria);
                    Long cantidad =
                            employeesRepository
                                    .countByCategoria(
                                            categoria
                                    );
                    dto.setCantidadEmpleados(cantidad);
                    return dto;
                })
                .toList();
    }
    // ============================
    // GET BY ID
    // ============================
    @Override
    public  CategoriaResponseDTO getById(Long id){
        Categoria cat = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExcepcion("Categoria no encontrada" + id));
        return categoriaMapper.toDTO(cat);
    }
    // ============================
    // CREATE CATEGORIA
    // ============================
    @Override
    public CategoriaResponseDTO create(CategoriaRequestDTO requestDTO){
        if(categoriaRepository.existsByCodigo(requestDTO.getCodigo())){
            throw new ResourceAlreadyExistsException(
                    "Ya existe una categoria con ese codigo"
            );
        };
        Categoria cat = categoriaMapper.toEntity(requestDTO);
        Categoria saved = categoriaRepository.save(cat);
        return categoriaMapper.toDTO(saved);
    }
    // ============================
    // UPDATE CATEGORIA
    // ============================
    @Override
    public CategoriaResponseDTO update(Long id, CategoriaUpdateDTO updateDTO){
        Categoria cat = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExcepcion("Categoria no encontrada" + id));
        if(categoriaRepository.existsByCodigoAndIdNot(updateDTO.getCodigo(), id)){
            throw new ResourceAlreadyExistsException(
                    "Ya existe una categoria con ese codigo"
            );
        };
        categoriaMapper.updateEntity(updateDTO,cat);
        Categoria update = categoriaRepository.save(cat);
        return categoriaMapper.toDTO(update);
    }
    // ============================
    // DELETE CATEGORIA
    // ============================
    @Override
    public void delete(Long id){
        Categoria cat = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExcepcion("Categoria no encontrada" + id));
        if(employeesRepository.existsByCategoria_Id(id)){
            throw new RuntimeException("No se puede eliminar la categoría porque tiene empleados asociados");
        }
        categoriaRepository.delete(cat);
    }
    // ============================
    // GENERAR REPORTES
    // ============================
    @Override
    public CategoriaReporteDTO generarReporte() throws ExecutionException, InterruptedException{
        CompletableFuture<Long> total =
                reporteService.obtenerTotalCategorias();
        CompletableFuture<Long> activos =
                reporteService.obtenerCategoriasActivas();
        CompletableFuture<Long> inactivos =
                reporteService.obtenerCategoriasInactivas();
        CompletableFuture.allOf(
                total,
                activos,
                inactivos
        ).join();
        return new CategoriaReporteDTO(
                total.get(),
                activos.get(),
                inactivos.get()
        );
    }
}
