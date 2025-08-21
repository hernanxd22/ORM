package org.example;

import jakarta.persistence.*;

import java.util.ArrayList;
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Medico extends Persona{
    private int idMedico;
    private int matricula;
    private long calula;
    @ManyToMany
    @JoinTable(
            name = "medico_especialidad",
            joinColumns = @JoinColumn(name = "medico_id"),
            inverseJoinColumns = @JoinColumn(name = "especialidad_id")
    )
    private ArrayList <Especialidad> especialidads= new ArrayList<>();
    @OneToMany(mappedBy = "medico")
    private ArrayList<Turno> turnos=new ArrayList<>();
    public Medico() {
    }

    public Medico(int idPersona, String nombre, String apellido, long dni, Domicilio domicilio, int idMedico, int matricula, long calula) {
        super(idPersona, nombre, apellido, dni, domicilio);
        this.idMedico = idMedico;
        this.matricula = matricula;
        this.calula = calula;
    }
    public void addEspecialidad(Especialidad especialidad){
        this.especialidads.add(especialidad);
    }
    public void addTurno(Turno turno){
        this.turnos.add(turno);
    }
}
