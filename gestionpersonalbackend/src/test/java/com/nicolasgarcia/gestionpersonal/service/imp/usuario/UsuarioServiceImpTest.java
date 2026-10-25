package com.nicolasgarcia.gestionpersonal.service.imp.usuario;
import com.nicolasgarcia.gestionpersonal.dto.usuario.UsuarioRequestDTO;
import com.nicolasgarcia.gestionpersonal.dto.usuario.UsuarioResponseDTO;
import com.nicolasgarcia.gestionpersonal.dto.usuario.UsuarioUpdateDTO;
import com.nicolasgarcia.gestionpersonal.dto.usuario.UsuarioUpdateMeDTO;
import com.nicolasgarcia.gestionpersonal.entity.Usuario;
import com.nicolasgarcia.gestionpersonal.enums.usuario.Rol;
import com.nicolasgarcia.gestionpersonal.exception.ResourceAlreadyExistsException;
import com.nicolasgarcia.gestionpersonal.mapper.usuario.UsuarioMapper;
import com.nicolasgarcia.gestionpersonal.repository.usuario.UsuarioRepository;
import com.nicolasgarcia.gestionpersonal.security.CustomUserDetails;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;

import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceImpTest {
    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private UsuarioMapper usuarioMapper;

    @Mock
    private Authentication authentication;

    @Mock
    private CustomUserDetails customUserDetails;

    @InjectMocks
    private UsuarioServiceImp usuarioService;

    Long id = 5L;

    UsuarioRequestDTO requestDTO = UsuarioRequestDTO.builder()
            .nombre("Nicolas")
            .apellido("Garcia")
            .username("nicolas123")
            .email("Oficial Multiple")
            .password("123")
            .rol(Rol.valueOf("ADMIN"))
            .build();

    UsuarioUpdateDTO updateDTO = UsuarioUpdateDTO.builder()
            .nombre("Nicolas")
            .apellido("Garcia")
            .username("nicolas123")
            .email("Oficial Multiple")
            .rol(Rol.valueOf("ADMIN"))
            .estado(true)
            .build();

    UsuarioUpdateMeDTO updateMeDTO = UsuarioUpdateMeDTO.builder()
            .nombre("Nicolas")
            .apellido("Garcia")
            .username("nicolas123")
            .email("Oficial Multiple")
            .build();

    Usuario usuario = Usuario.builder()
            .nombre("Nicolas")
            .apellido("Oficial")
            .username("nicolas123")
            .email("nicolas@gmail.com")
            .password("123")
            .rol(Rol.valueOf("ADMIN"))
            .build();

    UsuarioResponseDTO responseDTO = UsuarioResponseDTO.builder()
            .nombre("Nicolas")
            .apellido("Garcia")
            .username("nicolas123")
            .email("Oficial Multiple")
            .rol(Rol.valueOf("ADMIN"))
            .estado(true)
            .build();

    @Test
    void deberiaObtenerTodosLosUsuarios() {
        // Arrange: preparamos los objetos simulados
        Usuario usuario = mock(Usuario.class);

        UsuarioResponseDTO dto =
                mock(UsuarioResponseDTO.class);

        when(usuarioRepository.findAll())
                .thenReturn(List.of(usuario));
        when(usuarioMapper.toDTO(usuario))
                .thenReturn(dto);

        // Act: ejecutamos el método del servicio
        List<UsuarioResponseDTO> resultado = usuarioService.getAll();

        // Assert: verificamos el resultado
        assertEquals(1, resultado.size());
        assertEquals(dto, resultado.get(0));
        // Verify: verificamos las llamadas
        verify(usuarioRepository).findAll();
        verify(usuarioMapper).toDTO(usuario);
    }

    @Test
    void deberiaObtenerElUsuarioActual() {
        Usuario usuario1 = mock(Usuario.class);
        UsuarioResponseDTO dto = mock(UsuarioResponseDTO.class);
        when(authentication.getPrincipal())
                .thenReturn(customUserDetails);
        when(customUserDetails.getUsuario())
                .thenReturn(usuario1);
        when(usuarioMapper.toDTO(usuario1))
                .thenReturn(dto);
        // Act
        UsuarioResponseDTO resultado =
                usuarioService.obtenerUsuarioActual(authentication);
        assertEquals(dto,resultado);
        verify(authentication).getPrincipal();
        verify(customUserDetails).getUsuario();
        verify(usuarioMapper).toDTO(usuario1);
    }
    @Test
    void deberiaActualizarElUsuarioActual() {
        Usuario usuario1 = mock(Usuario.class);
        UsuarioResponseDTO dto = mock(UsuarioResponseDTO.class);
        UsuarioUpdateMeDTO dtoEntrada = mock(UsuarioUpdateMeDTO.class);
        when(authentication.getPrincipal())
                .thenReturn(customUserDetails);
        when(customUserDetails.getUsuario())
                .thenReturn(usuario1);
        when(usuarioMapper.updateMeEntity(dtoEntrada,usuario1))
                .thenReturn(usuario1);
        when(usuarioRepository.save(usuario1))
                .thenReturn(usuario1);
        when(usuarioMapper.toDTO(usuario1))
                .thenReturn(dto);
        when(dtoEntrada.getEmail())
                .thenReturn("nombre@gmail.com");
        when(dtoEntrada.getUsername())
                .thenReturn("nombre");
        when(usuarioRepository.existsByEmail("nombre@gmail.com"))
                .thenReturn(false);
        when(usuarioRepository.existsByUsername("nombre"))
                .thenReturn(false);
        // Act: ejecutamos el método del servicio
        UsuarioResponseDTO resultado = usuarioService.acctualizarUsuarioActual(authentication,dtoEntrada);
        assertEquals(dto,resultado);
        verify(customUserDetails).getUsuario();
        verify(usuarioMapper).updateMeEntity(dtoEntrada,usuario1);
        verify(authentication).getPrincipal();
        verify(usuarioMapper).toDTO(usuario1);
        verify(usuarioRepository).save(usuario1);
    }

    @Test
    void deberiaLanzarExcepcionSiElEmailYaExiste() {
        Usuario usuario1 = mock(Usuario.class);
        UsuarioUpdateMeDTO dtoEntrada = mock(UsuarioUpdateMeDTO.class);
        when(authentication.getPrincipal())
                .thenReturn(customUserDetails);
        when(customUserDetails.getUsuario())
                .thenReturn(usuario1);
        when(dtoEntrada.getEmail())
                .thenReturn("nombre@gmail.com");
        when(usuarioRepository.existsByEmail("nombre@gmail.com"))
                .thenReturn(true);
        // Act + Assert
        assertThrows(
                ResourceAlreadyExistsException.class,
                () -> usuarioService.acctualizarUsuarioActual(
                        authentication, dtoEntrada
                )
        );
        // Verify
        verify(usuarioRepository, never()).save(any());
        verify(usuarioMapper, never()).updateMeEntity(any(), any());
    }

    @Test
    void deberiaLanzarExcepcionSiElUsernameYaExiste() {
        Usuario usuario1 = mock(Usuario.class);
        UsuarioUpdateMeDTO dtoEntrada = mock(UsuarioUpdateMeDTO.class);
        when(authentication.getPrincipal())
                .thenReturn(customUserDetails);
        when(customUserDetails.getUsuario())
                .thenReturn(usuario1);
        when(dtoEntrada.getEmail())
                .thenReturn("nombre@gmail.com");
        when(dtoEntrada.getUsername())
                .thenReturn("nombre");
        when(usuarioRepository.existsByEmail("nombre@gmail.com"))
                .thenReturn(false);
        when(usuarioRepository.existsByUsername("nombre"))
                .thenReturn(true);
        // Act + Assert
        assertThrows(
                ResourceAlreadyExistsException.class,
                () -> usuarioService.acctualizarUsuarioActual(
                        authentication, dtoEntrada
                )
        );
        // Verify
        verify(usuarioRepository, never()).save(any());
        verify(usuarioMapper, never()).updateMeEntity(any(), any());
    }



    @Test
    void deberiaObtenerUsuarioPorId() {
        // Arrange: preparamos los objetos simulados
        Usuario usuario = mock(Usuario.class);

        UsuarioResponseDTO dto =
                mock(UsuarioResponseDTO.class);

        when(usuarioRepository.findById(id))
                .thenReturn(Optional.of(usuario));
        when(usuarioMapper.toDTO(usuario))
                .thenReturn(dto);

        // Act: ejecutamos el método del servicio
        UsuarioResponseDTO resultado = usuarioService.getById(id);

        assertEquals(dto,resultado);

        // Verify: verificamos las llamadas
        verify(usuarioRepository).findById(id);
        verify(usuarioMapper).toDTO(usuario);
    }

    @Test
    void deberiaEliminarUnUsuario(){
        when(usuarioRepository.findById(id))
                .thenReturn(Optional.of(usuario));

        // Act: ejecutamos el método del servicio
        usuarioService.delete(id);

        // Verify: verificamos las llamadas
        verify(usuarioRepository).findById(id);
        verify(usuarioRepository).delete(usuario);
    }

    @Test
    void deberiaCrearUnUsuario(){
        when(usuarioMapper.toEntity(requestDTO))
                .thenReturn(usuario);
        when(usuarioRepository.save(usuario))
                .thenReturn(usuario);
        when(usuarioMapper.toDTO(usuario))
                .thenReturn(responseDTO);

        // Act: ejecutamos el método del servicio
        UsuarioResponseDTO resultado = usuarioService.create(requestDTO);

        assertEquals(responseDTO,resultado);

        // Verify: verificamos las llamadas
        verify(usuarioMapper).toEntity(requestDTO);
        verify(usuarioRepository).save(usuario);
        verify(usuarioMapper).toDTO(usuario);
    }
    @Test
    void deberiaModificarUnUsuario(){
        when(usuarioRepository.findById(id))
                .thenReturn(Optional.ofNullable(usuario));
        when(usuarioMapper.updateEntity(updateDTO,usuario))
                .thenReturn(usuario);
        when(usuarioRepository.save(usuario))
                .thenReturn(usuario);
        when(usuarioMapper.toDTO(usuario))
                .thenReturn(responseDTO);

        // Act: ejecutamos el método del servicio
        UsuarioResponseDTO resultado = usuarioService.update(id,updateDTO);

        assertEquals(responseDTO,resultado);

        // Verify: verificamos las llamadas
        verify(usuarioRepository).findById(id);
        verify(usuarioMapper).updateEntity(updateDTO,usuario);
        verify(usuarioRepository).save(usuario);
        verify(usuarioMapper).toDTO(usuario);
    }
    @Test
    void deberiaModificarElUsuarioAuthenticado(){

    }




}
