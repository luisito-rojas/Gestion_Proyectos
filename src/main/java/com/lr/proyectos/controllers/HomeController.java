package com.lr.proyectos.controllers;

import com.lr.proyectos.mappers.ProyectoMapper;
import com.lr.proyectos.model.Proyecto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/")
public class HomeController {

    @Autowired
    private ProyectoMapper proyectoMapper;


    /*
    @GetMapping({"/",""})
        - Este método responderá cuando se haga una petición GET a la raíz del controlador.
        - {"/",""} significa que funcionará tanto si accedes a:
            /proyectos/
              o
            /proyectos
        - Ejemplo:
            Si tu controlador está anotado con @RequestMapping("/proyectos"), entonces al abrir 👉 http://localhost:8080/proyectos se ejecutará este método.

    @GetMapping({"/",""})
    public String mostrarPaginaDeInicio(Model model){
        List<Proyecto> proyectos = proyectoMapper.getAllProyectos();
        model.addAttribute("proyectos",proyectos);
        return "proyectos/listaProyectos";
    }

     */



        @GetMapping
        public String home(){
            return "index";
        }



}