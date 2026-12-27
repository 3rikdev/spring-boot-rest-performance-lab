package br.com.rikjavaproject.gestao_despesas.controller;

import br.com.rikjavaproject.gestao_despesas.custom_messages.ErrorMessage;
import br.com.rikjavaproject.gestao_despesas.entity.Despesas;
import br.com.rikjavaproject.gestao_despesas.useCases.BuscarUseCase;
import br.com.rikjavaproject.gestao_despesas.useCases.CadastroDespesasUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/gestao")
public class GestaoDespesasController {

    @Autowired
    BuscarUseCase buscarUseCase;

    @Autowired
    CadastroDespesasUseCase cadastroDespesasUseCase;
    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody Despesas despesas){

        try{
            var result = cadastroDespesasUseCase.execute(despesas);
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e){
            var errorMessage =  new ErrorMessage(e.getMessage(), "INVALID_PARAMS");
            return ResponseEntity.status(400).body(errorMessage);
        }

    }

    @GetMapping("/{email}")
    public List<Despesas> findByEmailAndDate(@PathVariable String email, @RequestParam(required = false) LocalDate data) {

        return buscarUseCase.execute(email, data);
    }

}
