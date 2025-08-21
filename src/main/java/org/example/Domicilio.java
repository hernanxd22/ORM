package org.example;

import jakarta.persistence.*;

@Entity
@Table(name = "domicilio")
public class Domicilio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idDomicilio;
    private String localidad;
    private String calle;
    private int numero;
    @OneToOne
    @JoinColumn(name = "persona_id")
    private Persona persona;

    public Domicilio() {
    }

    public Domicilio(Persona persona, int idDomicilio, String calle, int numero, String localidad) {
        this.persona = persona;
        this.idDomicilio = idDomicilio;
        this.calle = calle;
        this.numero = numero;
        this.localidad = localidad;
    }
}
