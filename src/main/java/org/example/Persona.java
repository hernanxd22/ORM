package org.example;

import jakarta.persistence.*;

@Entity
@Table(name = "personas")
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPersona;
    private String nombre;
    private String apellido;
    private long dni;
    @OneToOne(mappedBy = "persona",cascade = CascadeType.ALL)
    private Domicilio domicilio;

    public Persona() {
    }

    public Persona(int idPersona, String nombre, String apellido, long dni, Domicilio domicilio) {
        this.idPersona = idPersona;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.domicilio = domicilio;
    }
}
