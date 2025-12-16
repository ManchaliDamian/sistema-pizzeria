package com.pizzeria.repositorio;

import com.pizzeria.modelo.Pizza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PizzaRepository extends JpaRepository<Pizza, Long> {

    List<Pizza> findByDisponibleTrue();

    List<Pizza> findByNombreContainingIgnoreCase(String nombre);

}

