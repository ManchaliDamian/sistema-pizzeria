package com.pizzeria.servicio;

import com.pizzeria.modelo.Promocion;
import com.pizzeria.repositorio.PromocionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PromocionService {

    private final PromocionRepository promocionRepository;

    @Transactional(readOnly = true)
    public List<Promocion> obtenerTodasLasPromociones() {
        return promocionRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Promocion> obtenerPromocionesActivas() {
        return promocionRepository.findByActivaTrue();
    }

    @Transactional(readOnly = true)
    public List<Promocion> obtenerPromocionesVigentes() {
        return promocionRepository.findPromocionesVigentes(LocalDate.now());
    }

    @Transactional(readOnly = true)
    public Optional<Promocion> obtenerPromocionPorId(Long id) {
        return promocionRepository.findById(id);
    }

    @Transactional
    public Promocion crearPromocion(Promocion promocion) {
        return promocionRepository.save(promocion);
    }

    @Transactional
    public Promocion actualizarPromocion(Long id, Promocion promocionActualizada) {
        return promocionRepository.findById(id)
                .map(promocion -> {
                    promocion.setNombre(promocionActualizada.getNombre());
                    promocion.setDescripcion(promocionActualizada.getDescripcion());
                    promocion.setDescuentoPorcentaje(promocionActualizada.getDescuentoPorcentaje());
                    promocion.setFechaInicio(promocionActualizada.getFechaInicio());
                    promocion.setFechaFin(promocionActualizada.getFechaFin());
                    promocion.setActiva(promocionActualizada.getActiva());
                    promocion.setUrlFoto(promocionActualizada.getUrlFoto());
                    return promocionRepository.save(promocion);
                })
                .orElseThrow(() -> new RuntimeException("Promoción no encontrada con id: " + id));
    }

    @Transactional
    public void eliminarPromocion(Long id) {
        promocionRepository.deleteById(id);
    }

    @Transactional
    public Promocion cambiarEstadoPromocion(Long id, Boolean activa) {
        return promocionRepository.findById(id)
                .map(promocion -> {
                    promocion.setActiva(activa);
                    return promocionRepository.save(promocion);
                })
                .orElseThrow(() -> new RuntimeException("Promoción no encontrada con id: " + id));
    }

}

