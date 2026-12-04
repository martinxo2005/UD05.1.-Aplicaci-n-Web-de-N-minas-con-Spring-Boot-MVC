package com.empresa.nominas.domain;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Empleados")
public class Empleado implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "dni", length = 9)
    private String dni;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "sexo", nullable = false)
    private char sexo;

    @Column(name = "categoria", nullable = false)
    private int categoria;

    @Column(name = "anyos", nullable = false)
    private int anyos;

    public Empleado() {}

    public Empleado(String dni, String nombre, char sexo, int categoria, int anyos) {
        this.dni = dni;
        this.nombre = nombre;
        this.sexo = sexo;
        this.categoria = categoria;
        this.anyos = anyos;
    }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public char getSexo() { return sexo; }
    public void setSexo(char sexo) { this.sexo = sexo; }

    public int getCategoria() { return categoria; }
    public void setCategoria(int categoria) { this.categoria = categoria; }

    public int getAnyos() { return anyos; }
    public void setAnyos(int anyos) { this.anyos = anyos; }
}