package com.pizzeria;


import com.pizzeria.modelo.Promocion;
import com.pizzeria.repositorio.PromocionRepository;
import com.pizzeria.servicio.PromocionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PromocionServiceTest {

    @Mock
    private PromocionRepository promocionRepository;

    @InjectMocks
    private PromocionService promocionService;

    private Promocion promocion;

    @BeforeEach
    void setUp() {
        promocion = new Promocion();
        promocion.setId(1L);
        promocion.setNombre("2x1 en Pizzas");
        promocion.setDescripcion("Compra una pizza y lleva la segunda gratis");
        promocion.setDescuentoPorcentaje(50.0);
        promocion.setFechaInicio(LocalDate.now());
        promocion.setFechaFin(LocalDate.now().plusDays(7));
        promocion.setActiva(true);
    }

    @Test
    void obtenerTodasLasPromociones_DebeRetornarListaDePromociones() {
        List<Promocion> promociones = Arrays.asList(promocion);
        when(promocionRepository.findAll()).thenReturn(promociones);

        List<Promocion> resultado = promocionService.obtenerTodasLasPromociones();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(promocionRepository, times(1)).findAll();
    }

    @Test
    void obtenerPromocionesActivas_DebeRetornarSoloPromocionesActivas() {
        List<Promocion> promociones = Arrays.asList(promocion);
        when(promocionRepository.findByActivaTrue()).thenReturn(promociones);

        List<Promocion> resultado = promocionService.obtenerPromocionesActivas();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertTrue(resultado.get(0).getActiva());
        verify(promocionRepository, times(1)).findByActivaTrue();
    }


    @Test
    void obtenerPromocionPorId_CuandoExiste_DebeRetornarPromocion() {
        when(promocionRepository.findById(1L)).thenReturn(Optional.of(promocion));

        Optional<Promocion> resultado = promocionService.obtenerPromocionPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("2x1 en Pizzas", resultado.get().getNombre());
        verify(promocionRepository, times(1)).findById(1L);
    }

    @Test
    void obtenerPromocionPorId_CuandoNoExiste_DebeRetornarVacio() {
        when(promocionRepository.findById(anyLong())).thenReturn(Optional.empty());

        Optional<Promocion> resultado = promocionService.obtenerPromocionPorId(999L);

        assertFalse(resultado.isPresent());
        verify(promocionRepository, times(1)).findById(999L);
    }

    @Test
    void crearPromocion_DebeGuardarYRetornarPromocion() {
        when(promocionRepository.save(any(Promocion.class))).thenReturn(promocion);

        Promocion resultado = promocionService.crearPromocion(promocion);

        assertNotNull(resultado);
        assertEquals("2x1 en Pizzas", resultado.getNombre());
        verify(promocionRepository, times(1)).save(promocion);
    }

    @Test
    void actualizarPromocion_CuandoExiste_DebeActualizarYRetornar() {
        Promocion promocionActualizada = new Promocion();
        promocionActualizada.setNombre("3x2 en Pizzas");
        promocionActualizada.setDescripcion("Compra 2 pizzas y lleva la tercera gratis");
        promocionActualizada.setDescuentoPorcentaje(33.0);
        promocionActualizada.setFechaInicio(LocalDate.now());
        promocionActualizada.setFechaFin(LocalDate.now().plusDays(14));
        promocionActualizada.setActiva(true);

        when(promocionRepository.findById(1L)).thenReturn(Optional.of(promocion));
        when(promocionRepository.save(any(Promocion.class))).thenReturn(promocion);

        Promocion resultado = promocionService.actualizarPromocion(1L, promocionActualizada);

        assertNotNull(resultado);
        verify(promocionRepository, times(1)).findById(1L);
        verify(promocionRepository, times(1)).save(any(Promocion.class));
    }

    @Test
    void actualizarPromocion_CuandoNoExiste_DebeLanzarExcepcion() {
        when(promocionRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            promocionService.actualizarPromocion(999L, promocion);
        });
    }

    @Test
    void eliminarPromocion_DebeEliminarPromocion() {
        doNothing().when(promocionRepository).deleteById(1L);

        promocionService.eliminarPromocion(1L);

        verify(promocionRepository, times(1)).deleteById(1L);
    }

    @Test
    void cambiarEstadoPromocion_CuandoExiste_DebeActualizarEstado() {
        when(promocionRepository.findById(1L)).thenReturn(Optional.of(promocion));
        when(promocionRepository.save(any(Promocion.class))).thenReturn(promocion);

        Promocion resultado = promocionService.cambiarEstadoPromocion(1L, false);

        assertNotNull(resultado);
        verify(promocionRepository, times(1)).findById(1L);
        verify(promocionRepository, times(1)).save(any(Promocion.class));
    }
}
