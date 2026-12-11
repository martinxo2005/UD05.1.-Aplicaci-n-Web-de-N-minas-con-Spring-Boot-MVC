package com.empresa.nominas.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.empresa.nominas.domain.Empleado;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, String> {

    @Query("SELECT e FROM Empleado e WHERE " +
           "(:dni IS NULL OR :dni = '' OR e.dni LIKE CONCAT('%', :dni, '%')) AND " +
           "(:nombre IS NULL OR :nombre = '' OR e.nombre LIKE CONCAT('%', :nombre, '%')) AND " +
           "(:sexo IS NULL OR e.sexo = :sexo) AND " +
           "(:categoria IS NULL OR e.categoria = :categoria) AND " +
           "(:anyos IS NULL OR e.anyos = :anyos)")
    List<Empleado> buscarFiltrado(
            @Param("dni") String dni,
            @Param("nombre") String nombre,
            @Param("sexo") Character sexo,
            @Param("categoria") Integer categoria,
            @Param("anyos") Integer anyos);
}