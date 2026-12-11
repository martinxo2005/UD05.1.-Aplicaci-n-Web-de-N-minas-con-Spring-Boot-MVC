package com.empresa.nominas.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.empresa.nominas.domain.Empleado;
import com.empresa.nominas.domain.EmpleadoSalarioDTO;
import com.empresa.nominas.domain.Nomina;
import com.empresa.nominas.repository.EmpleadoRepository;
import com.empresa.nominas.repository.NominaRepository;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {

    private static final int[] SUELDO_BASE = {
        50000, 70000, 90000, 110000, 130000,
        150000, 170000, 190000, 210000, 230000
    };

    private final EmpleadoRepository empleadoRepository;
    private final NominaRepository nominaRepository;

    public EmpleadoServiceImpl(EmpleadoRepository empleadoRepository, NominaRepository nominaRepository) {
        this.empleadoRepository = empleadoRepository;
        this.nominaRepository = nominaRepository;
    }

    @Override
    public int calcularSueldo(Empleado emp) {
        if (emp.getCategoria() < 1 || emp.getCategoria() > 10 || emp.getAnyos() < 0) {
            throw new IllegalArgumentException("Categoría (1-10) o años trabajados no válidos.");
        }
        return SUELDO_BASE[emp.getCategoria() - 1] + 5000 * emp.getAnyos();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Empleado> listarTodos() {
        return empleadoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Empleado buscarPorDni(String dni) {
        return empleadoRepository.findById(dni).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public Integer obtenerSueldo(String dni) {
        return nominaRepository.findById(dni)
                .map(Nomina::getSueldo)
                .orElseGet(() -> {
                    Empleado emp = buscarPorDni(dni);
                    return (emp != null) ? calcularSueldo(emp) : null;
                });
    }

    @Override
    @Transactional(readOnly = true)
    public EmpleadoSalarioDTO obtenerEmpleadoConSalario(String dni) {
        Empleado emp = buscarPorDni(dni);
        if (emp == null) {
            return null;
        }
        return new EmpleadoSalarioDTO(emp, obtenerSueldo(dni));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Empleado> buscarFiltrado(String dni, String nombre, String sexo, Integer categoria, Integer anyos) {
        Character sexoChar = (sexo != null && !sexo.trim().isEmpty()) ? sexo.trim().toUpperCase().charAt(0) : null;
        return empleadoRepository.buscarFiltrado(dni, nombre, sexoChar, categoria, anyos);
    }

    @Override
    @Transactional
    public Empleado guardarOActualizarEmpleado(Empleado emp) {
        int nuevoSueldo = calcularSueldo(emp);
        Empleado guardado = empleadoRepository.save(emp);
        nominaRepository.save(new Nomina(guardado.getDni(), nuevoSueldo));
        return guardado;
    }
}