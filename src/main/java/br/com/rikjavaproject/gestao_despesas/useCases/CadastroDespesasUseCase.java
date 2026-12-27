package br.com.rikjavaproject.gestao_despesas.useCases;

import br.com.rikjavaproject.gestao_despesas.entity.Despesas;
import br.com.rikjavaproject.gestao_despesas.repository.DespesasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CadastroDespesasUseCase {

    /*SOLID (S = Single Responsibility Principle)
            (O = Open-Closed Principle)
            (L = Liskov Substitution Principle)
            (I = Interface Segregation Principle)
            (D = Dependency Inversion Principle)
     */
    @Autowired
    private DespesasRepository despesasRepository;

    public Despesas execute(Despesas despesas){

        if (despesas.getCategoria() == null || despesas.getData() == null ||
                despesas.getDescricao() == null || despesas.getEmail() == null){
            throw new IllegalArgumentException("Preencher todos os campos");
        }else{
            System.out.println("Sucesso na operacao!");
        }




        despesas = despesasRepository.save(despesas);
        return despesas;

    }

}
