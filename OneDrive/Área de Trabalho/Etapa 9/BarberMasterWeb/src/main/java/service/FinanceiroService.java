/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.barbermasterweb.service;

import br.com.senac.barbermasterweb.repository.FinanceiroRepository;
import br.com.senac.barbermasterweb.model.Financeiro;
import br.com.senac.barbermasterweb.model.Financeiro.TipoLancamento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class FinanceiroService {
     @Autowired
    private FinanceiroRepository lancamentoRepository;

   
    @Transactional
    public Financeiro adicionarReceita(String descricao, double valor) {
        Financeiro lancamento = new Financeiro(descricao, valor, LocalDate.now(), TipoLancamento.RECEITA);
        return lancamentoRepository.save(lancamento);
    }

   
    @Transactional
    public Financeiro adicionarDespesa(String descricao, double valor) {
        Financeiro lancamento = new Financeiro(descricao, valor, LocalDate.now(), TipoLancamento.DESPESA);
        return lancamentoRepository.save(lancamento);
    }

 
    public Map<String, Double> gerarRelatorioMensalAtual() {
        LocalDate hoje = LocalDate.now();
        LocalDate inicioDoMes = hoje.withDayOfMonth(1);
        LocalDate fimDoMes = hoje.withDayOfMonth(hoje.lengthOfMonth());

        double totalReceitas = lancamentoRepository.sumByTipoAndDataBetween(TipoLancamento.RECEITA, inicioDoMes, fimDoMes);
        double totalDespesas = lancamentoRepository.sumByTipoAndDataBetween(TipoLancamento.DESPESA, inicioDoMes, fimDoMes);
        double saldoFinal = totalReceitas - totalDespesas;

        Map<String, Double> relatorio = new HashMap<>();
        relatorio.put("lucro", totalReceitas);
        relatorio.put("gastos", totalDespesas);
        relatorio.put("saldo", saldoFinal);

        return relatorio;
    }

   
    @Transactional
    public void fecharRelatorioMensal() {
      
        LocalDate hoje = LocalDate.now();
        LocalDate inicioDoMes = hoje.withDayOfMonth(1);
        LocalDate fimDoMes = hoje.withDayOfMonth(hoje.lengthOfMonth());

        List<Financeiro> lancamentosDoMes = lancamentoRepository.findAllByDataBetween(inicioDoMes, fimDoMes);
        lancamentoRepository.deleteAll(lancamentosDoMes);
    }
}
