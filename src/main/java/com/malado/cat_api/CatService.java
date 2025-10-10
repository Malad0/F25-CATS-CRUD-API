package com.malado.cat_api;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class CatService {

    private final CatRepository repo;

    public CatService(CatRepository repo) {
        this.repo = repo;
    }

    public List<Cat> getAll() {
        return repo.findAll();
    }

    public Cat getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Cat not found: " + id));
    }

    public Cat create(Cat cat) {
        return repo.save(cat);
    }

    public Cat update(Long id, Cat updated) {
        Cat existing = getById(id);
        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setSpecies(updated.getSpecies());
        existing.setAge(updated.getAge());
        existing.setActiveDate(updated.getActiveDate());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<Cat> bySpecies(String species) {
        return repo.findBySpeciesIgnoreCase(species);
    }

    public List<Cat> searchByName(String q) {
        return repo.findByNameContainingIgnoreCase(q);
    }
}