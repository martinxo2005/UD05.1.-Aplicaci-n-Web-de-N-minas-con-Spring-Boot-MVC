package com.empresa.nominas.domain;

public class EmpleadoSalarioDTO {
    private String dni;
    private String nombre;
    private char sexo;
    private int categoria;
    private int anyos;
    private int sueldo;

    public EmpleadoSalarioDTO() {}

    public EmpleadoSalarioDTO(Empleado emp, int sueldo) {
        this.dni = emp.getDni();
        this.nombre = emp.getNombre();
        this.sexo = emp.getSexo();
        this.categoria = emp.getCategoria();
        this.anyos = emp.getAnyos();
        this.sueldo = sueldo;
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

    public int getSueldo() { return sueldo; }
    public void setSueldo(int sueldo) { this.sueldo = sueldo; }
}