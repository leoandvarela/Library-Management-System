package com.microservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import jakarta.persistence.OneToMany; // Novo Import
import jakarta.persistence.CascadeType; // Novo Import
import java.util.List; // Novo Import

@Data
@Entity
@Table(name="Livro")
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    private String titulo;

    
    private String diretor;

    
    private String genero;

    
    private String sinopse;

    private Integer anoLancamento;
    
    @OneToMany(mappedBy = "livro", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Analise> analises;
}