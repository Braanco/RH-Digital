package br.com.rh.projeto.domain;

import br.com.rh.projeto.Enum.Status;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table
public class Ferias {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "colaborador_id",referencedColumnName = "id")
    private Colaborador colaborador;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    @Enumerated(value = EnumType.STRING)
    private Status status;

    public Ferias() {
    }

    public Ferias(Colaborador colaborador, LocalDate dataInicio, LocalDate dataFim, Status status) {
        this.colaborador = colaborador;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Colaborador getColaborador() {
        return colaborador;
    }

    public void setColaborador(Colaborador colaborador) {
        this.colaborador = colaborador;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}

