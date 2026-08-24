package com.ifpr.prova.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ifpr.prova.model.Calculo;

public interface CalculoRepository extends JpaRepository <Calculo, Long>  {
    
    public List<Calculo> findByPrazo (Double prazo);

    public Calculo findTopByOrderByDataSimulacaoDesc();
}
