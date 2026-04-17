package com.example.lab3_gtics.entity;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "mascota")
public class Mascota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    @Column(name = "nombre", length = 50)
    private String nombre;
    @Column(name = "especie", length = 50)
    private String especie;
    @Column(name = "raza", length = 50)
    private String raza;
    @Column(name = "edad")
    private Integer edad;
    @Column(name = "nombre_dueno", length = 100)
    private String nombre_dueno;
    @Column(name = "telefono", length = 20)
    private String telefono;
    @Column(name = "estado")
    private Boolean estado;






}
