package pe.edu.cibertec.tareas_api.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pe.edu.cibertec.tareas_api.model.Proyecto;
import pe.edu.cibertec.tareas_api.model.Tarea;
import pe.edu.cibertec.tareas_api.repository.ProyectoRepository;
import pe.edu.cibertec.tareas_api.repository.TareaRepository;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TareaServiceTest {

    @Mock
    private TareaRepository tareaRepository;

    @Mock
    private ProyectoRepository proyectoRepository;

    @InjectMocks
    private TareaService tareaService;

    @Test
    void listarTodos_DeberiaRetornarLista() {
        Tarea tarea = new Tarea();
        when(tareaRepository.findAll()).thenReturn(Collections.singletonList(tarea));

        List<Tarea> resultado = tareaService.listarTodos();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
    }

    @Test
    void crear_Exitoso() {
        Proyecto proyecto = new Proyecto();
        proyecto.setId(1L);
        proyecto.setActivo(true);

        Tarea tarea = new Tarea(null, "Tarea 1", "Desc", "PENDIENTE", "MEDIA", proyecto, true);

        when(proyectoRepository.findById(1L)).thenReturn(Optional.of(proyecto));
        when(tareaRepository.save(any(Tarea.class))).thenReturn(tarea);

        Tarea resultado = tareaService.crear(tarea);

        assertNotNull(resultado);
        assertEquals("PENDIENTE", resultado.getEstado());
    }

    @Test
    void crear_EstadoInvalido_DeberiaLanzarExcepcion() {
        Tarea tarea = new Tarea();
        tarea.setEstado("ESTADO_INVALIDO");
        tarea.setPrioridad("MEDIA");

        assertThrows(RuntimeException.class, () -> {
            tareaService.crear(tarea);
        });
    }
}