package com.empresa.nominas.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.empresa.nominas.domain.Empleado;
import com.empresa.nominas.service.EmpleadoService;

@Controller
public class EmpleadoWebController {

    private final EmpleadoService empleadoService;

    public EmpleadoWebController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @GetMapping("/listarEmpleados")
    public String listarEmpleados(Model model) {
        model.addAttribute("listaEmpleados", empleadoService.listarTodos());
        return "mostrarEmpleados";
    }

    @GetMapping("/buscarSalario")
    public String formularioBuscarSalario() {
        return "buscarSalario";
    }

    @PostMapping("/buscarSalario")
    public String buscarSalario(@RequestParam("dni") String dni, Model model) {
        Empleado emp = empleadoService.buscarPorDni(dni);
        if (emp == null) {
            model.addAttribute("mensajeError", "No se encontró ningún empleado con DNI: " + dni);
            return "error";
        }
        model.addAttribute("empleado", emp);
        model.addAttribute("salario", empleadoService.obtenerSueldo(dni));
        return "mostrarSalario";
    }

    @GetMapping("/buscarEmpleados")
    public String formularioBuscarEmpleados() {
        return "buscarEmpleados";
    }

    @PostMapping("/buscarEmpleados")
    public String buscarEmpleados(
            @RequestParam(value = "dni", required = false) String dni,
            @RequestParam(value = "nombre", required = false) String nombre,
            @RequestParam(value = "sexo", required = false) String sexo,
            @RequestParam(value = "categoria", required = false) Integer categoria,
            @RequestParam(value = "anyos", required = false) Integer anyos,
            Model model) {
        model.addAttribute("resultados", empleadoService.buscarFiltrado(dni, nombre, sexo, categoria, anyos));
        return "resultadoBusqueda";
    }

    @GetMapping("/cargarEmpleado")
    public String cargarEmpleado(@RequestParam("dni") String dni, Model model) {
        Empleado emp = empleadoService.buscarPorDni(dni);
        if (emp == null) {
            model.addAttribute("mensajeError", "Empleado no encontrado con DNI: " + dni);
            return "error";
        }
        model.addAttribute("empleado", emp);
        model.addAttribute("salario", empleadoService.obtenerSueldo(dni));
        return "modificarEmpleado";
    }

    @PostMapping("/modificarEmpleado")
    public String modificarEmpleado(@ModelAttribute Empleado empleado, Model model) {
        try {
            empleadoService.guardarOActualizarEmpleado(empleado);
            return "redirect:/listarEmpleados";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("mensajeError", ex.getMessage());
            return "error";
        }
    }
}