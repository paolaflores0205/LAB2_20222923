package com.example.lab3_gtics.repository;

import com.example.lab3_gtics.entity.Mascota;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MascotaRepository extends JpaRepository<Mascota, Integer> {
    @Query(value = "select m.* from mascota m " +
            "where m.nombre like %?1% " +
            "or m.especie like %?1% " +
            "or m.estado like %?1% " , nativeQuery = true)
    List<Mascota> listaFiltrosMascota(String buscar);


    @Transactional
    @Modifying
    @Query(nativeQuery = true,
            value = "update mascota set nombre=?2, set edad=?3, set especie=?4, set raza=?5, set telefono=?6, set nombre_dueno=?7" +
                    "where id=?1")
    void actualizarEmployee( Integer mascotaId, String nombre, Integer edad, String especie, String raza, String telefono, String nombre_dueno);



}
