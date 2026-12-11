package com.empresa.nominas.service;

import java.util.List;
import com.empresa.nominas.domain.Empleado;
import com.empresa.nominas.domain.EmpleadoSalarioDTO;

public interface EmpleadoService {
    int calcularSueldo(Empleado emp);
    List<Empleado> listarTodos();
    Empleado buscarPorDni(String dni);
    Integer obtenerSueldo(String dni);
    EmpleadoSalarioDTO obtenerEmpleadoConSalario(String dni);
    List<Empleado> buscarFiltrado(String dni, String nombre, String sexo, Integer categoria, Integer anyos);
    Empleado guardarOActualizarEmpleado(Empleado emp);
}