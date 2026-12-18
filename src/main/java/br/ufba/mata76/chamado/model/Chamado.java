package br.ufba.mata76.chamado.model;

import jakarta.persistence.*;

@Entity
@Table(name = "chamados")
public class Chamado {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 120)
    private String titulo;

    @Column(nullable = false, length = 120)
    private String solicitante;

    @Column(nullable = false, length = 120)
    private String setor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Prioridade prioridade;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    public Chamado(){

    }

    public Chamado(String titulo,String solicitante,String setor, Prioridade prioridade, Status status){
        this.prioridade = prioridade;
        this.status = status;
        this.setor = setor;
        this.solicitante = solicitante;
        this.titulo = titulo;
    }

    public Integer getId(){return id;}
    public String getTitulo(){return titulo;}
    public String getSolicitante(){return solicitante;}
    public String getSetor(){return setor;}
    public Prioridade getPrioridade (){return prioridade;}
    public Status getStatus(){return status;}

    public void setTitulo(String titulo){this.titulo = titulo;}
    public void setSolicitante(String solicitante){this.solicitante = solicitante;}
    public void setSetor(String setor){this.setor = setor;}
    public void setPrioridade (Prioridade prioridade){this.prioridade = prioridade;}
    public void setStatus(Status status){this.status = status;}
}