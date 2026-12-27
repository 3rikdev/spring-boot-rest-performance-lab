package br.com.rikjavaproject.gestao_despesas.useCases;

import br.com.rikjavaproject.gestao_despesas.entity.Despesas;
import br.com.rikjavaproject.gestao_despesas.repository.DespesasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BuscarUseCase {

    @Autowired
    private DespesasRepository despesasRepository;

    public List<Despesas> execute(String email, LocalDate data){
        List<Despesas> despesas;
        if(data != null){
            despesas = despesasRepository.findByEmailAndData(email, data);
        }else{
            despesas = despesasRepository.findByEmail(email);
        }

        return despesas;
    }
}
