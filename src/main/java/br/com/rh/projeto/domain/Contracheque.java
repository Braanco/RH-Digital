package br.com.rh.projeto.domain;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

@Entity
@Table
public class Contracheque {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "colaborador_id",referencedColumnName = "id")
    private Colaborador colaborador;
    YearMonth mesReferencia;
    BigDecimal salarioBase;
    BigDecimal descontos;
    BigDecimal beneficios;
    BigDecimal salarioLiquido;

    public Contracheque(){

    }

    public Contracheque(Colaborador colaborador, YearMonth mesReferencia, BigDecimal salarioBase, BigDecimal descontos, BigDecimal beneficios, BigDecimal salarioLiquido) {
        this.colaborador = colaborador;
        this.mesReferencia = mesReferencia;
        this.salarioBase = salarioBase;
        this.descontos = descontos;
        this.beneficios = beneficios;
        this.salarioLiquido = salarioLiquido;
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

    public YearMonth getMesReferencia() {
        return mesReferencia;
    }

    public void setMesReferencia(YearMonth mesReferencia) {
        this.mesReferencia = mesReferencia;
    }

    public BigDecimal getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(BigDecimal salarioBase) {
        this.salarioBase = salarioBase;
    }

    public BigDecimal getDescontos() {
        return descontos;
    }

    public void setDescontos(BigDecimal descontos) {
        this.descontos = descontos;
    }

    public BigDecimal getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(BigDecimal beneficios) {
        this.beneficios = beneficios;
    }

    public BigDecimal getSalarioLiquido() {
        return salarioLiquido;
    }

    public void setSalarioLiquido(BigDecimal salarioLiquido) {
        this.salarioLiquido = salarioLiquido;
    }
}
