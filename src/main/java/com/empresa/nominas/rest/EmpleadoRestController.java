package com.empresa.nominas.rest;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.empresa.nominas.domain.Empleado;
import com.empresa.nominas.domain.EmpleadoSalarioDTO;
import com.empresa.nominas.service.EmpleadoService;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoRestController {

    private final EmpleadoService empleadoService;

    public EmpleadoRestController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    @GetMapping
    public ResponseEntity<List<Empleado>> listarTodosJson() {
        return ResponseEntity.ok(empleadoService.listarTodos());
    }

    @GetMapping("/{dni}")
    public ResponseEntity<?> obtenerEmpleadoJson(@PathVariable("dni") String dni) {
        Empleado emp = empleadoService.buscarPorDni(dni);
        if (emp == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe ningún empleado con DNI: " + dni);
        }
        return ResponseEntity.ok(emp);
    }

    @GetMapping("/{dni}/salario")
    public ResponseEntity<?> obtenerSalarioJson(@PathVariable("dni") String dni) {
        EmpleadoSalarioDTO dto = empleadoService.obtenerEmpleadoConSalario(dni);
        if (dto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se puede calcular el salario: DNI " + dni + " no encontrado.");
        }
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Empleado>> buscarFiltradoJson(
            @RequestParam(value = "dni", required = false) String dni,
            @RequestParam(value = "nombre", required = false) String nombre,
            @RequestParam(value = "sexo", required = false) String sexo,
            @RequestParam(value = "categoria", required = false) Integer categoria,
            @RequestParam(value = "anyos", required = false) Integer anyos) {
        return ResponseEntity.ok(empleadoService.buscarFiltrado(dni, nombre, sexo, categoria, anyos));
    }

    @PostMapping
    public ResponseEntity<?> crearEmpleadoJson(@RequestBody Empleado empleado) {
        try {
            Empleado creado = empleadoService.guardarOActualizarEmpleado(empleado);
            return ResponseEntity.status(HttpStatus.CREATED).body(creado);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @PutMapping("/{dni}")
    public ResponseEntity<?> actualizarEmpleadoJson(@PathVariable("dni") String dni, @RequestBody Empleado empleado) {
        if (empleadoService.buscarPorDni(dni) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se puede actualizar: DNI " + dni + " no encontrado.");
        }
        try {
            empleado.setDni(dni);
            Empleado actualizado = empleadoService.guardarOActualizarEmpleado(empleado);
            return ResponseEntity.ok(actualizado);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}