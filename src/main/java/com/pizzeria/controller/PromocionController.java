package com.pizzeria.controller;

import com.pizzeria.modelo.Promocion;
import com.pizzeria.servicio.PromocionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/promociones")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PromocionController {

    private final PromocionService promocionService;

    // Endpoints públicos - para usuarios sin autenticación
    @GetMapping
    public ResponseEntity<List<Promocion>> obtenerTodasLasPromociones() {
        return ResponseEntity.ok(promocionService.obtenerTodasLasPromociones());
    }

    @GetMapping("/activas")
    public ResponseEntity<List<Promocion>> obtenerPromocionesActivas() {
        return ResponseEntity.ok(promocionService.obtenerPromocionesActivas());
    }

    @GetMapping("/vigentes")
    public ResponseEntity<List<Promocion>> obtenerPromocionesVigentes() {
        return ResponseEntity.ok(promocionService.obtenerPromocionesVigentes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Promocion> obtenerPromocionPorId(@PathVariable Long id) {
        return promocionService.obtenerPromocionPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Endpoints para administrador - requieren autenticación (para futura implementación)
    @PostMapping
    public ResponseEntity<Promocion> crearPromocion(@RequestBody Promocion promocion) {
        Promocion promocionCreada = promocionService.crearPromocion(promocion);
        return ResponseEntity.status(HttpStatus.CREATED).body(promocionCreada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Promocion> actualizarPromocion(
            @PathVariable Long id,
            @RequestBody Promocion promocion) {
        try {
            Promocion promocionActualizada = promocionService.actualizarPromocion(id, promocion);
            return ResponseEntity.ok(promocionActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<Promocion> cambiarEstadoPromocion(
            @PathVariable Long id,
            @RequestBody Map<String, Boolean> body) {
        try {
            Boolean activa = body.get("activa");
            Promocion promocionActualizada = promocionService.cambiarEstadoPromocion(id, activa);
            return ResponseEntity.ok(promocionActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPromocion(@PathVariable Long id) {
        promocionService.eliminarPromocion(id);
        return ResponseEntity.noContent().build();
    }

}

