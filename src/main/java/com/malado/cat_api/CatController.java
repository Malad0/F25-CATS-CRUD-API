package com.malado.cat_api;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cats")
@CrossOrigin // helpful if you test from a browser or front-end
public class CatController {

    private final CatService service;

    public CatController(CatService service) {
        this.service = service;
    }

    @GetMapping
    public List<Cat> all() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Cat byId(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Cat create(@RequestBody Cat cat) {
        return service.create(cat);
    }

    @PutMapping("/{id}")
    public Cat update(@PathVariable Long id, @RequestBody Cat cat) {
        return service.update(id, cat);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // category/species example
    @GetMapping("/category/{species}")
    public List<Cat> bySpecies(@PathVariable String species) {
        return service.bySpecies(species);
    }

    // search by name substring: /api/cats/search?name=li
    @GetMapping("/search")
    public List<Cat> search(@RequestParam String name) {
        return service.searchByName(name);
    }
}