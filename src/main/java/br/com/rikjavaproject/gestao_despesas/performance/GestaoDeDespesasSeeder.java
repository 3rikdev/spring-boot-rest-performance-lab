package br.com.rikjavaproject.gestao_despesas.performance;

import br.com.rikjavaproject.gestao_despesas.entity.Despesas;
import br.com.rikjavaproject.gestao_despesas.repository.DespesasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

//@Component
public class GestaoDeDespesasSeeder implements CommandLineRunner {

    @Autowired
    DespesasRepository despesasRepository;

    @Override
    public void run(String... args) throws Exception {
        List<Despesas> despesasLst = new ArrayList<>();
        System.out.println("Iniciando geracao de seed");

        for(int i=0; i<150000; i++){
            Despesas despesas = new Despesas();
            despesas.setDescricao("Gasto nº: " + i);
            despesas.setValor(BigDecimal.valueOf(10 + (i % 50)));
            despesas.setData(LocalDate.now().minusDays((i % 30)));
            despesas.setCategoria("TESTE");
            despesas.setEmail("performance@gmail.com");

            despesasLst.add(despesas);
        }

        despesasRepository.saveAll(despesasLst);
        System.out.println("Finalizada geracao de seed");

    }
}
