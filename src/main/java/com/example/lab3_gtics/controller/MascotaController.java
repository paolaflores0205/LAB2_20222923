package com.example.lab3_gtics.controller;

import com.example.lab3_gtics.entity.Mascota;
import com.example.lab3_gtics.repository.MascotaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class MascotaController {
    final MascotaRepository mascotaRepository;

    public MascotaController(MascotaRepository mascotaRepository) {
        this.mascotaRepository = mascotaRepository;
    }


    @GetMapping("/lista")
    public String listarDistribuidoras(Model model, @RequestParam(name = "buscar", required=false) String buscar){
        List<Mascota> listaMascotas;

        if(buscar != null && !buscar.isEmpty()){
            listaMascotas = mascotaRepository.listaFiltrosMascota(buscar);
        }else{
            listaMascotas = mascotaRepository.findAll();
        }
        model.addAttribute("listaMascotas", listaMascotas);
        model.addAttribute("busquedaAnterior", buscar);
        return "lista";

    }

    @GetMapping("/nuevo")
    public String nuevoEmFrm(Model model){

        return "/newMascota";
    }

    @PostMapping("/guardarNuevo")
    public String guardarMas(Mascota mascota){
        mascotaRepository.save(mascota);
        return "redirect:/lista";
    }


}
