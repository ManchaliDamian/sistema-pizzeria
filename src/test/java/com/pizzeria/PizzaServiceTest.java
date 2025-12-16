package com.pizzeria;

import com.pizzeria.modelo.Pizza;
import com.pizzeria.repositorio.PizzaRepository;
import com.pizzeria.servicio.PizzaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PizzaServiceTest {

    @Mock
    private PizzaRepository pizzaRepository;

    @InjectMocks
    private PizzaService pizzaService;

    private Pizza pizza;

    @BeforeEach
    void setUp() {
        pizza = new Pizza();
        pizza.setId(1L);
        pizza.setNombre("Margarita");
        pizza.setDescripcion("Pizza clásica con tomate y mozzarella");
        pizza.setPrecio(10.99);
        pizza.setUrlFoto("http://ejemplo.com/margarita.jpg");
        pizza.setDisponible(true);
    }

    @Test
    void obtenerTodasLasPizzas_DebeRetornarListaDePizzas() {
        List<Pizza> pizzas = Arrays.asList(pizza);
        when(pizzaRepository.findAll()).thenReturn(pizzas);

        List<Pizza> resultado = pizzaService.obtenerTodasLasPizzas();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(pizzaRepository, times(1)).findAll();
    }

    @Test
    void obtenerPizzasDisponibles_DebeRetornarSoloPizzasDisponibles() {
        List<Pizza> pizzas = Arrays.asList(pizza);
        when(pizzaRepository.findByDisponibleTrue()).thenReturn(pizzas);

        List<Pizza> resultado = pizzaService.obtenerPizzasDisponibles();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertTrue(resultado.get(0).getDisponible());
        verify(pizzaRepository, times(1)).findByDisponibleTrue();
    }

    @Test
    void obtenerPizzaPorId_CuandoExiste_DebeRetornarPizza() {
        when(pizzaRepository.findById(1L)).thenReturn(Optional.of(pizza));

        Optional<Pizza> resultado = pizzaService.obtenerPizzaPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Margarita", resultado.get().getNombre());
        verify(pizzaRepository, times(1)).findById(1L);
    }

    @Test
    void obtenerPizzaPorId_CuandoNoExiste_DebeRetornarVacio() {
        when(pizzaRepository.findById(anyLong())).thenReturn(Optional.empty());

        Optional<Pizza> resultado = pizzaService.obtenerPizzaPorId(999L);

        assertFalse(resultado.isPresent());
        verify(pizzaRepository, times(1)).findById(999L);
    }

    @Test
    void buscarPizzasPorNombre_DebeRetornarPizzasCoincidentes() {
        List<Pizza> pizzas = Arrays.asList(pizza);
        when(pizzaRepository.findByNombreContainingIgnoreCase("Marg")).thenReturn(pizzas);

        List<Pizza> resultado = pizzaService.buscarPizzasPorNombre("Marg");

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(pizzaRepository, times(1)).findByNombreContainingIgnoreCase("Marg");
    }

    @Test
    void crearPizza_DebeGuardarYRetornarPizza() {
        when(pizzaRepository.save(any(Pizza.class))).thenReturn(pizza);

        Pizza resultado = pizzaService.crearPizza(pizza);

        assertNotNull(resultado);
        assertEquals("Margarita", resultado.getNombre());
        verify(pizzaRepository, times(1)).save(pizza);
    }

    @Test
    void actualizarPizza_CuandoExiste_DebeActualizarYRetornar() {
        Pizza pizzaActualizada = new Pizza();
        pizzaActualizada.setNombre("Pepperoni");
        pizzaActualizada.setDescripcion("Pizza con pepperoni");
        pizzaActualizada.setPrecio(12.99);
        pizzaActualizada.setUrlFoto("http://ejemplo.com/pepperoni.jpg");
        pizzaActualizada.setDisponible(true);

        when(pizzaRepository.findById(1L)).thenReturn(Optional.of(pizza));
        when(pizzaRepository.save(any(Pizza.class))).thenReturn(pizza);

        Pizza resultado = pizzaService.actualizarPizza(1L, pizzaActualizada);

        assertNotNull(resultado);
        verify(pizzaRepository, times(1)).findById(1L);
        verify(pizzaRepository, times(1)).save(any(Pizza.class));
    }

    @Test
    void actualizarPizza_CuandoNoExiste_DebeLanzarExcepcion() {
        when(pizzaRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            pizzaService.actualizarPizza(999L, pizza);
        });
    }

    @Test
    void actualizarPrecio_CuandoExiste_DebeActualizarPrecio() {
        when(pizzaRepository.findById(1L)).thenReturn(Optional.of(pizza));
        when(pizzaRepository.save(any(Pizza.class))).thenReturn(pizza);

        Pizza resultado = pizzaService.actualizarPrecio(1L, 15.99);

        assertNotNull(resultado);
        verify(pizzaRepository, times(1)).findById(1L);
        verify(pizzaRepository, times(1)).save(any(Pizza.class));
    }

    @Test
    void eliminarPizza_DebeEliminarPizza() {
        doNothing().when(pizzaRepository).deleteById(1L);

        pizzaService.eliminarPizza(1L);

        verify(pizzaRepository, times(1)).deleteById(1L);
    }

    @Test
    void cambiarDisponibilidad_CuandoExiste_DebeActualizarDisponibilidad() {
        when(pizzaRepository.findById(1L)).thenReturn(Optional.of(pizza));
        when(pizzaRepository.save(any(Pizza.class))).thenReturn(pizza);

        Pizza resultado = pizzaService.cambiarDisponibilidad(1L, false);

        assertNotNull(resultado);
        verify(pizzaRepository, times(1)).findById(1L);
        verify(pizzaRepository, times(1)).save(any(Pizza.class));
    }
}