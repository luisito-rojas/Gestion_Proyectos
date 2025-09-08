package com.lr.proyectos.controllers;


import com.lr.proyectos.mappers.DepartamentoMapper;
import com.lr.proyectos.mappers.EmpleadoMapper;
import com.lr.proyectos.model.Departamento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/departamentos")
public class DepartamentoController {

    @Autowired
    private DepartamentoMapper departamentoMapper;

    @Autowired
    private EmpleadoMapper empleadoMapper;

    @GetMapping
    public String listarDepartamentos(Model model){
        List<Departamento> departamentos = departamentoMapper.getAllDepartamentos();

        model.addAttribute("departamentos",departamentos);
        return "departamento/listaDepartamentos";
    }

    @GetMapping("/{id}")
    public String mostrarDetallesDepartamento(@PathVariable int id, Model model){
        Departamento departamento = departamentoMapper.getDepartamentoById(id);
        model.addAttribute("departamento",departamento);
        return "departamento/detallesDepartamento";
    }

    @GetMapping("/crear")
    public String mostrarFormularioCreacionDepartamento(Model model){
        model.addAttribute("departamento",new Departamento());
        return "departamento/crearDepartamento";
    }

    @PostMapping("/crear")
    public String crearDepartamento(@ModelAttribute Departamento departamento){
        departamentoMapper.insertDepartamento(departamento);
        return "redirect:/departamentos";
    }

    @GetMapping("/{id}/editar")
    public String mostrarFormularioEdicionDepartamento(@PathVariable int id,Model model){
        Departamento departamento = departamentoMapper.getDepartamentoById(id);
        model.addAttribute("departamento",departamento);
        return "departamento/editarDepartamento";
    }

    @PostMapping("/{id}/editar")
    public String editarDepartamento(@PathVariable int id,@ModelAttribute Departamento departamento){
        departamento.setId(id);
        departamentoMapper.updateDepartamento(departamento);
        return "redirect:/departamentos";
    }


    @GetMapping("/{id}/eliminar")
    public String eliminarDepartamento(@PathVariable int id){
        empleadoMapper.deleteProyectoEmpleadoByDepartamentoId(id);
        empleadoMapper.deleteEmpleadosByDepartamentoId(id);
        departamentoMapper.deleteDepartamento(id);
        return "redirect:/departamentos";
    }


}



