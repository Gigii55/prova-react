package com.ifpr.prova.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ifpr.prova.model.Calculo;
import com.ifpr.prova.repository.CalculoRepository;

@Service
public class ServiceCalculo {
    
    @Autowired 
    private CalculoRepository calculoRepository;

    public Calculo calularValorFinal(Calculo calc){
        
        Double resultado = 0.0;

        if(calc.getTipoJuro().equals("COMPOSTO")){
            resultado = calc.getValorInicial()*Math.pow(1+(calc.getJurosMensais()/100), calc.getPrazo());
        }
        else if (calc.getTipoJuro().equals("SIMPLES") ){
            resultado = calc.getValorInicial()*(1+(calc.getJurosMensais()/100)*calc.getPrazo());
            
        }

        resultado = Math.round(resultado * 100.0) / 100.0;
        
        calc.setValorFinal(resultado);

         return calc;
    }

    public Calculo adicionarCalculo (Calculo calc){
        calularValorFinal(calc);
        return calculoRepository.save(calc);
    }

    public void excluirCalculo(Long id) {
       Calculo acha = calculoRepository.findById(id).get();
       calculoRepository.delete(acha);
    }

    public void excluirTodos(){
        calculoRepository.deleteAll();
    }

    public List<Calculo> listar (){
        return calculoRepository.findAll();
    }

    public List<Calculo> filtrarPorPrazo(Double prazo) {
        return calculoRepository.findByPrazo(prazo);
    }

    public LocalDateTime mostrarDataAcesso (){
        return LocalDateTime.now();
    }

    public Long quantidadeSimulacoes (){
        return calculoRepository.count();
    }

    public Double valorFinalMedio (){
        Double soma= 0.0;
      List<Calculo> lista = listar();
      for(Calculo calc : lista){
        soma += calc.getValorFinal();
      }
      return soma/lista.size();
    }

    public LocalDateTime ultimaSimulacao (){
        Calculo ultimo = calculoRepository.findTopByOrderByDataSimulacaoDesc();
        return ultimo.getDataSimulacao();
    }
}
