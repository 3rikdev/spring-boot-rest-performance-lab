package br.com.rikjavaproject.gestao_despesas.performance;

import br.com.rikjavaproject.gestao_despesas.entity.Despesas;
import br.com.rikjavaproject.gestao_despesas.repository.DespesasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StopWatch;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/gestao/performance")
@RestController
@EnableCaching
public class GestaoDespesasPerformance {

    @Autowired
    DespesasRepository repository;

    @GetMapping("/sem-paginacao")
    public ResponseEntity<List<Despesas>> listarSemPaginacao(){

        long inicio = System.currentTimeMillis();
        var despesas = repository.findAll();

        long fim = System.currentTimeMillis();
        System.out.println("Tempo (Sem paginacao): " + (fim - inicio) + "ms");
        return ResponseEntity.ok(despesas);
    }

    @GetMapping("/com-paginacao") //localhost:8080?page=10&size=10
    public ResponseEntity<Page<Despesas>> listarComPaginacao(Pageable pageable){

        StopWatch stopWatch = new StopWatch();
        stopWatch.start();

        var despesas = repository.findAll(pageable);

        stopWatch.stop();
        System.out.println("Tempo (Com paginacao): " + stopWatch.getTotalTimeMillis() + "ms");
        return ResponseEntity.ok(despesas);
    }

    @GetMapping("/com-paginacao/{email}") //localhost:8080?page=10&size=10
    public ResponseEntity<Page<Despesas>> listarComPaginacao(@PathVariable String email, Pageable pageable){

        StopWatch stopWatch = new StopWatch();
        stopWatch.start();

        var despesas = repository.findByEmail(email, pageable);

        stopWatch.stop();
        System.out.println("Tempo (Com paginacao): " + stopWatch.getTotalTimeMillis() + "ms");
        return ResponseEntity.ok(despesas);
    }

    @Cacheable(value = "gastosPorEmailCache", key = "#email + '-' + #pageable.pageNumber + '-' + #pageable.pageSize + '-'")
    @GetMapping ("/cache/{email}")
    public ResponseEntity<Page<Despesas>> cacheComPaginacao(@PathVariable String email, Pageable pageable) {

        StopWatch stopWatch = new StopWatch();
        stopWatch.start();

        var despesas = repository.findByEmail(email, pageable);

        stopWatch.stop();
        System.out.println("Tempo (Com paginacao): " + stopWatch.getTotalTimeMillis() + "ms");
        return ResponseEntity.ok(despesas);
    }
}
