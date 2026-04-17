package com.example.lab3_gtics.controller;

import com.example.lab3_gtics.entity.Mascota;
import com.example.lab3_gtics.repository.MascotaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class MascotaController {
    final MascotaRepository mascotaRepository;

    public MascotaController(MascotaRepository mascotaRepository) {
        this.mascotaRepository = mascotaRepository;
    }


    @GetMapping("/lista")
    public String listarDistribuidoras(Model model){
        List<Mascota> listaMascotas = mascotaRepository.findAll();
        model.addAttribute("listaMascotas",listaMascotas);
        return "/lista";
    }

}
