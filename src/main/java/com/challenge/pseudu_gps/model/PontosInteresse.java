package com.challenge.pseudu_gps.model;
import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
@Entity
@Table(name = "tb_pontos_interesse")
public class PontosInteresse {
    @Id
    @GeneratedValue
    private Long id;
    private String nome;
    private long x;
    private long y;

    public PontosInteresse(String nome, long x, long y) {
        this.nome = nome;
        this.x = x;
        this.y = y;
    }

    public PontosInteresse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public long getX() {
        return x;
    }

    public void setX(long x) {
        this.x = x;
    }

    public long getY() {
        return y;
    }

    public void setY(long y) {
        this.y = y;
    }
    
}
