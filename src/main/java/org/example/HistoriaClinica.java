package org.example;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Date;
@Entity
@Table(name ="historiaClinica")
public class HistoriaClinica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idHistoriaClinica;
    private int numero;
    private Date fechaAlta;
    @OneToOne
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;
    @OneToMany(mappedBy = "historiaClinica")
    private ArrayList<DetalleHistoriaClinica>detalleHistoriaClinicas=new ArrayList<>();

    public HistoriaClinica() {
    }

    public HistoriaClinica(int idHistoriaClinica, int numero, Date fechaAlta, Paciente paciente, ArrayList<DetalleHistoriaClinica> detalleHistoriaClinicas) {
        this.idHistoriaClinica = idHistoriaClinica;
        this.numero = numero;
        this.fechaAlta = fechaAlta;
        this.paciente = paciente;
        this.detalleHistoriaClinicas = detalleHistoriaClinicas;
    }
    public void addDetalleHistoriaClinica(DetalleHistoriaClinica detalleHistoriaClinica){
        this.detalleHistoriaClinicas.add(detalleHistoriaClinica);
    }
}
