package com.ifpr.prova.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Entity
@Data
public class Calculo {
    
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Positive
   
    private Double valorInicial;

    @Positive
    @Column(nullable = true)
    private Double valorFinal;

    @Positive
    private Double jurosMensais;

    @Positive
    private Double prazo;

    @NotBlank
    private String tipoJuro;
    
    @CreationTimestamp
    private LocalDateTime dataSimulacao;


}
