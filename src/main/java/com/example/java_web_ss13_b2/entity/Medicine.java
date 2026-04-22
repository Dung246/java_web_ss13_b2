package com.example.java_web_ss13_b2.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "medicines")
public class Medicine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "unit")
    private String unit;

    //Constructor
    public Medicine() {
    }
    public Medicine(String name, String unit) {
        this.name = name;
        this.unit = unit;
    }
    public Medicine(Long id, String name, String unit) {
        this.id = id;
        this.name = name;
        this.unit = unit;
    }
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setUnit(String unit) {
        this.unit = unit;
    }
    @Override
    public String toString() {
        return "Medicine{" + "id=" + id + ", name='" + name + '\'' + ", unit='" + unit + '\'' + '}';
    }
}