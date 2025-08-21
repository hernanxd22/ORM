package org.example;

import jakarta.persistence.*;

import java.util.ArrayList;
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Paciente extends Persona{
    private int idPaciente;
    private int nroSocio;
    @OneToMany(mappedBy = "paciente")
    private ArrayList<Turno> turnos =new ArrayList<>();
    @OneToOne(mappedBy = "paciente")
    private HistoriaClinica historiaClinica;
    public Paciente() {
    }
    public Paciente(int idPersona, String nombre, String apellido, long dni, Domicilio domicilio, int idPaciente, int nroSocio, ArrayList<Turno> turnos, HistoriaClinica historiaClinica) {
        super(idPersona, nombre, apellido, dni, domicilio);
        this.idPaciente = idPaciente;
        this.nroSocio = nroSocio;
        this.turnos = turnos;
        this.historiaClinica = historiaClinica;
    }

    public void addTurno(Turno turno){
        this.turnos.add(turno);
    }
}
