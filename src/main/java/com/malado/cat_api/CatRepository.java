package com.malado.cat_api;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CatRepository extends JpaRepository<Cat, Long> {
    List<Cat> findBySpeciesIgnoreCase(String species);
    List<Cat> findByNameContainingIgnoreCase(String namePart);
}