package com.example.lab3_gtics.repository;

import com.example.lab3_gtics.entity.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MascotaRepository extends JpaRepository<Mascota, Integer> {
    @Query(value = "select m.* from mascota m " +
            "where m.nombre like %?1% " +
            "or m.especie like %?1% " +
            "or m.estado like %?1% " , nativeQuery = true)
    List<Mascota> listaFiltrosMascota(String buscar);



}
