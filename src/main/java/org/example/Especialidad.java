package org.example;

import jakarta.persistence.*;

import java.util.ArrayList;
@Entity
@Table(name ="especialidad")
public class Especialidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idEspecialidad;
    private String denominacion;
    @ManyToMany(mappedBy = "especialidades")
    private ArrayList<Medico>medicos=new ArrayList<>();

    public Especialidad(int idEspecialidad, String denominacion, ArrayList<Medico> medicos) {
        this.idEspecialidad = idEspecialidad;
        this.denominacion = denominacion;
        this.medicos = medicos;
    }
    public void addMedico(Medico medico){
        this.medicos.add(medico);
    }
}
