package pe.edu.cibertec.tareas_api.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pe.edu.cibertec.tareas_api.model.Usuario;
import pe.edu.cibertec.tareas_api.repository.UsuarioRepository;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    // a) listarTodos()
    @Test
    void listarTodos_DeberiaRetornarLista() {
        // Arrange
        Usuario usuario = new Usuario(1L, "Test", "test@mail.com", "USER", true);
        when(usuarioRepository.findAll()).thenReturn(Collections.singletonList(usuario));

        // Act
        List<Usuario> resultado = usuarioService.listarTodos();

        // Assert
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(usuarioRepository, times(1)).findAll();
    }

    // b) buscarPorId_Exitoso()
    @Test
    void buscarPorId_Exitoso() {
        // Arrange
        Usuario usuario = new Usuario(1L, "Test", "test@mail.com", "USER", true);
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        Optional<Usuario> resultado = usuarioService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Test", resultado.get().getNombre());
    }

    @Test
    void crear_Exitoso() {
        // Arrange
        Usuario usuario = new Usuario(null, "Nuevo", "nuevo@mail.com", "USER", true);
        Usuario usuarioGuardado = new Usuario(1L, "Nuevo", "nuevo@mail.com", "USER", true);

        when(usuarioRepository.existsByEmail(usuario.getEmail())).thenReturn(false);
        when(usuarioRepository.save(usuario)).thenReturn(usuarioGuardado);

        Usuario resultado = usuarioService.crear(usuario);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
    }
}