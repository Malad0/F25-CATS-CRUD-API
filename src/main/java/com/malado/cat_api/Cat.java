package com.malado.cat_api;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cats")
public class Cat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long animalId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, length = 2000)
    private String description;

    @Column(nullable = false)
    private String species;

    private double age;

    private LocalDate activeDate;

    public Cat() {}

    public Cat(String name, String description, String species, double age, LocalDate activeDate) {
        this.name = name;
        this.description = description;
        this.species = species;
        this.age = age;
        this.activeDate = activeDate;
    }

    public Long getAnimalId() { return animalId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getSpecies() { return species; }
    public double getAge() { return age; }
    public LocalDate getActiveDate() { return activeDate; }

    public void setAnimalId(Long id) { this.animalId = id; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setSpecies(String species) { this.species = species; }
    public void setAge(double age) { this.age = age; }
    public void setActiveDate(LocalDate activeDate) { this.activeDate = activeDate; }
}