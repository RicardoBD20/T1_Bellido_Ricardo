package pe.edu.cibertec.tareas_api.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pe.edu.cibertec.tareas_api.model.Proyecto;
import pe.edu.cibertec.tareas_api.model.Usuario;
import pe.edu.cibertec.tareas_api.repository.ProyectoRepository;
import pe.edu.cibertec.tareas_api.repository.UsuarioRepository;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProyectoServiceTest {

    @Mock
    private ProyectoRepository proyectoRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private ProyectoService proyectoService;

    @Test
    void listarTodos_DeberiaRetornarLista() {
        Proyecto proyecto = new Proyecto();
        when(proyectoRepository.findAll()).thenReturn(Collections.singletonList(proyecto));

        List<Proyecto> resultado = proyectoService.listarTodos();

        assertNotNull(resultado);
        assertFalse(resultado.isEmpty());
    }

    @Test
    void buscarPorId_Exitoso() {
        Proyecto proyecto = new Proyecto();
        proyecto.setId(1L);
        proyecto.setNombre("Proyecto Alpha");
        when(proyectoRepository.findById(1L)).thenReturn(Optional.of(proyecto));

        Optional<Proyecto> resultado = proyectoService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Proyecto Alpha", resultado.get().getNombre());
    }


    @Test
    void crear_Exitoso() {
        Usuario usuario = new Usuario(1L, "User", "mail", "ROL", true);
        Proyecto proyecto = new Proyecto(null, "Proy", "Desc", LocalDate.now(), LocalDate.now().plusDays(5), usuario, true);

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(proyectoRepository.save(any(Proyecto.class))).thenReturn(proyecto);

        Proyecto resultado = proyectoService.crear(proyecto);

        assertNotNull(resultado);
    }

    @Test
    void crear_FechaInvalida_DeberiaLanzarExcepcion() {
        Proyecto proyecto = new Proyecto();
        proyecto.setFechaInicio(LocalDate.of(2024, 12, 31));
        proyecto.setFechaFin(LocalDate.of(2024, 1, 1));

        assertThrows(RuntimeException.class, () -> {
            proyectoService.crear(proyecto);
        });
    }
}