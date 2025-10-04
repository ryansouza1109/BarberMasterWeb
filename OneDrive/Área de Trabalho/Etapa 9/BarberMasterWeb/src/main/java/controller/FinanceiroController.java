package br.com.senac.barbermasterweb.controller;

import br.com.senac.barbermasterweb.service.FinanceiroService;
import br.com.senac.barbermasterweb.model.Financeiro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;


@RestController
@RequestMapping("/api/financeiro")
public class FinanceiroController {
    
    @Autowired
    private FinanceiroService financeiroService;

    // GET 
    @GetMapping("/relatorio-mensal")
    public ResponseEntity<Map<String, Double>> getRelatorioAtual() {
        Map<String, Double> relatorio = financeiroService.gerarRelatorioMensalAtual();
        return ResponseEntity.ok(relatorio);
    }

    // POST 
    @PostMapping("/receitas")
    public ResponseEntity<Financeiro> adicionarReceita(@RequestBody Map<String, Object> payload) {
        String descricao = (String) payload.get("descricao");
       
        double valor = ((Number) payload.get("valor")).doubleValue();
        
        Financeiro novaReceita = financeiroService.adicionarReceita(descricao, valor);
        return ResponseEntity.ok(novaReceita);
    }

  
    @PostMapping("/despesas")
    public ResponseEntity<Financeiro> adicionarDespesa(@RequestBody Map<String, Object> payload) {
        String descricao = (String) payload.get("descricao");
        double valor = ((Number) payload.get("valor")).doubleValue();

        Financeiro novaDespesa = financeiroService.adicionarDespesa(descricao, valor);
        return ResponseEntity.ok(novaDespesa);
    }

    // POST 
    @PostMapping("/fechar-mes")
    public ResponseEntity<String> fecharMes() {
        financeiroService.fecharRelatorioMensal();
        return ResponseEntity.ok("Relatório mensal fechado com sucesso!");
    }
    
}
