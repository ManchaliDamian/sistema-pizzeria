package com.pizzeria.controller;

import com.pizzeria.modelo.Pizza;
import com.pizzeria.servicio.PizzaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pizzas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PizzaController {

    private final PizzaService pizzaService;

    // Endpoints públicos - para usuarios sin autenticación
    @GetMapping
    public ResponseEntity<List<Pizza>> obtenerTodasLasPizzas() {
        return ResponseEntity.ok(pizzaService.obtenerTodasLasPizzas());
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<Pizza>> obtenerPizzasDisponibles() {
        return ResponseEntity.ok(pizzaService.obtenerPizzasDisponibles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pizza> obtenerPizzaPorId(@PathVariable Long id) {
        return pizzaService.obtenerPizzaPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Pizza>> buscarPizzasPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(pizzaService.buscarPizzasPorNombre(nombre));
    }

    // Endpoints para administrador - requieren autenticación (para futura implementación)
    @PostMapping
    public ResponseEntity<Pizza> crearPizza(@RequestBody Pizza pizza) {
        Pizza pizzaCreada = pizzaService.crearPizza(pizza);
        return ResponseEntity.status(HttpStatus.CREATED).body(pizzaCreada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pizza> actualizarPizza(
            @PathVariable Long id,
            @RequestBody Pizza pizza) {
        try {
            Pizza pizzaActualizada = pizzaService.actualizarPizza(id, pizza);
            return ResponseEntity.ok(pizzaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/precio")
    public ResponseEntity<Pizza> actualizarPrecio(
            @PathVariable Long id,
            @RequestBody Map<String, Double> body) {
        try {
            Double nuevoPrecio = body.get("precio");
            Pizza pizzaActualizada = pizzaService.actualizarPrecio(id, nuevoPrecio);
            return ResponseEntity.ok(pizzaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/disponibilidad")
    public ResponseEntity<Pizza> cambiarDisponibilidad(
            @PathVariable Long id,
            @RequestBody Map<String, Boolean> body) {
        try {
            Boolean disponible = body.get("disponible");
            Pizza pizzaActualizada = pizzaService.cambiarDisponibilidad(id, disponible);
            return ResponseEntity.ok(pizzaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPizza(@PathVariable Long id) {
        pizzaService.eliminarPizza(id);
        return ResponseEntity.noContent().build();
    }

}

