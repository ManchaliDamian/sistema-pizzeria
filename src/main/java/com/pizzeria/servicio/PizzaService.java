package com.pizzeria.servicio;

import com.pizzeria.modelo.Pizza;
import com.pizzeria.repositorio.PizzaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PizzaService {

    private final PizzaRepository pizzaRepository;

    @Transactional(readOnly = true)
    public List<Pizza> obtenerTodasLasPizzas() {
        return pizzaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Pizza> obtenerPizzasDisponibles() {
        return pizzaRepository.findByDisponibleTrue();
    }

    @Transactional(readOnly = true)
    public Optional<Pizza> obtenerPizzaPorId(Long id) {
        return pizzaRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Pizza> buscarPizzasPorNombre(String nombre) {
        return pizzaRepository.findByNombreContainingIgnoreCase(nombre);
    }

    @Transactional
    public Pizza crearPizza(Pizza pizza) {
        return pizzaRepository.save(pizza);
    }

    @Transactional
    public Pizza actualizarPizza(Long id, Pizza pizzaActualizada) {
        return pizzaRepository.findById(id)
                .map(pizza -> {
                    pizza.setNombre(pizzaActualizada.getNombre());
                    pizza.setDescripcion(pizzaActualizada.getDescripcion());
                    pizza.setPrecio(pizzaActualizada.getPrecio());
                    pizza.setUrlFoto(pizzaActualizada.getUrlFoto());
                    pizza.setDisponible(pizzaActualizada.getDisponible());
                    return pizzaRepository.save(pizza);
                })
                .orElseThrow(() -> new RuntimeException("Pizza no encontrada con id: " + id));
    }

    @Transactional
    public Pizza actualizarPrecio(Long id, Double nuevoPrecio) {
        return pizzaRepository.findById(id)
                .map(pizza -> {
                    pizza.setPrecio(nuevoPrecio);
                    return pizzaRepository.save(pizza);
                })
                .orElseThrow(() -> new RuntimeException("Pizza no encontrada con id: " + id));
    }

    @Transactional
    public void eliminarPizza(Long id) {
        pizzaRepository.deleteById(id);
    }

    @Transactional
    public Pizza cambiarDisponibilidad(Long id, Boolean disponible) {
        return pizzaRepository.findById(id)
                .map(pizza -> {
                    pizza.setDisponible(disponible);
                    return pizzaRepository.save(pizza);
                })
                .orElseThrow(() -> new RuntimeException("Pizza no encontrada con id: " + id));
    }

}

