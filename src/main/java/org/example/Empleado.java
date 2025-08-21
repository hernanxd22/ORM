package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Empleado extends Persona{
    private int idEmpleado;
    private int nroLegajo;
    private double sueldo;

    public Empleado() {
    }

    public Empleado(int idPersona, String nombre, String apellido, long dni, Domicilio domicilio, int idEmpleado, int nroLegajo, double sueldo) {
        super(idPersona, nombre, apellido, dni, domicilio);
        this.idEmpleado = idEmpleado;
        this.nroLegajo = nroLegajo;
        this.sueldo = sueldo;
    }
}
