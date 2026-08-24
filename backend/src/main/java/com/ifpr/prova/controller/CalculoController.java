package com.ifpr.prova.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ifpr.prova.model.Calculo;
import com.ifpr.prova.service.ServiceCalculo;


@RestController
@RequestMapping("/calculo")
@CrossOrigin(origins = "http://localhost:3000")
public class CalculoController {
    
    @Autowired
    private ServiceCalculo service;

    @PostMapping({"/calcular"})
    public Calculo calcular(@RequestBody Calculo calc) {
        return service.calularValorFinal(calc);
    }

    @PostMapping
    public Calculo adicionar (@RequestBody Calculo calc){
        return service.adicionarCalculo(calc);
    }

    @GetMapping
    public List<Calculo> listar (){
        return service.listar();
    }

    @GetMapping({"/prazo"})
    public List<Calculo> listarPorPrazo (@RequestParam Double prazo){
        return service.filtrarPorPrazo(prazo);
    }

    @DeleteMapping("/{id}")
    public void deletar (@PathVariable Long id){
        service.excluirCalculo(id);
    }

    @DeleteMapping("/todos")
     public void deletarTodos (){
        service.excluirTodos();
    }

    @GetMapping("/dataAcesso")
     public LocalDateTime mostrarData (){
        return service.mostrarDataAcesso();
    }

    @GetMapping("/quantSimulacoes")
     public Long quantidadeSimulacoes (){
        return service.quantidadeSimulacoes();
    }

    @GetMapping("/media")
     public Double media (){
        return service.valorFinalMedio();
    }

    @GetMapping("/ultimaSimulacao")
     public LocalDateTime ultima (){
        return service.ultimaSimulacao();
    }
}
