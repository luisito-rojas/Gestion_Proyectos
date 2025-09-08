package com.lr.proyectos.controllers;



import com.lr.proyectos.mappers.DepartamentoMapper;
import com.lr.proyectos.mappers.EmpleadoMapper;
import com.lr.proyectos.mappers.ProyectoMapper;
import com.lr.proyectos.model.Departamento;
import com.lr.proyectos.model.Empleado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/empleados")
public class EmpleadoController {

    @Autowired
    private EmpleadoMapper empleadoMapper;

    @Autowired
    private DepartamentoMapper departamentoMapper;

    @Autowired
    private ProyectoMapper proyectoMapper;

    @GetMapping("/crear")
    public String mostrarFormularioCreacionEmpleado(Model model){
        model.addAttribute("empleado",new Empleado());
        model.addAttribute("departamentos",departamentoMapper.getAllDepartamentos());
        return "empleados/crearEmpleado";
    }

    @PostMapping("/crear")
    public String crearEmpleado(@ModelAttribute Empleado empleado, @RequestParam("departamentoId") int departamentoId){
        Departamento departamento = departamentoMapper.getDepartamentoById(departamentoId);

        empleado.setDepartamento(departamento);
        empleadoMapper.insertEmpleado(empleado);
        return "redirect:/empleados";
    }

    @GetMapping("/{id}")
    public String mostrarDetallesEmpleado(@PathVariable int id,Model model){
        System.out.println("ID: " + id);
        System.out.println("empleadoMapper.getEmpleadoById(id): " + empleadoMapper.getEmpleadoById(id));

        Empleado empleado = empleadoMapper.getEmpleadoById(id);

        model.addAttribute("empleado",empleado);
        return "empleados/detallesEmpleado";
    }

    @GetMapping
    public String listarEmpleados(Model model){
        List<Empleado> empleados = empleadoMapper.getAllEmpleados();

        model.addAttribute("empleados",empleados);
        return "empleados/listaEmpleados";
    }

    @GetMapping("/{id}/editar")
    public String mostrarFormularioEdicionEmpleado(@PathVariable int id,Model model){
        Empleado empleado = empleadoMapper.getEmpleadoById(id);
        model.addAttribute("empleado",empleado);
        model.addAttribute("departamentos",departamentoMapper.getAllDepartamentos());
        return "empleados/editarEmpleado";
    }

    @PostMapping("/{id}/editar")
    public String editarEmpleado(@PathVariable int id,@ModelAttribute Empleado empleado){
        empleado.setId(id);
        empleadoMapper.updateEmpleado(empleado);
        return "redirect:/empleados";
    }

    @GetMapping("/{id}/eliminar")
    public String eliminarEmpleado(@PathVariable int id){
        empleadoMapper.deleteProyectoEmpleadoByEmpleadoId(id);
        empleadoMapper.deleteEmpleado(id);
        return "redirect:/empleados";
    }
}


