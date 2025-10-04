/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.barbermasterweb.controller;

import br.com.senac.barbermasterweb.service.ClienteService;
import br.com.senac.barbermasterweb.model.Agendamentos;
import br.com.senac.barbermasterweb.model.Cliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
     @Autowired
    private ClienteService clienteService;

    // POST 
    @PostMapping("/cadastrar")
    public ResponseEntity<Cliente> cadastrar(@RequestBody Cliente cliente) {
        Cliente novoCliente = clienteService.cadastrarNovoCliente(cliente); 
        return ResponseEntity.ok(novoCliente);
    }
    
    // POST 
    @PostMapping("/{id}/agendamentos")
    public ResponseEntity<Agendamentos> agendar(@PathVariable Long id, @RequestBody Map<String, Object> payload) {

        LocalDateTime dataHora = LocalDateTime.parse((String) payload.get("dataHora"));
        String descricao = (String) payload.get("descricao");
        String formaPagamento = (String) payload.get("formaPagamento");
        
        Agendamentos novoAgendamento = clienteService.agendarServico(id, dataHora, descricao, formaPagamento);
        return ResponseEntity.ok(novoAgendamento);
    }
    
    // DELETE
    @DeleteMapping("/agendamentos/{id}")
    public ResponseEntity<String> cancelarAgendamento(@PathVariable Long id) {
        try {
            clienteService.cancelarAgendamento(id);
            return ResponseEntity.ok("Agendamento cancelado com sucesso.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    


    @GetMapping("/{id}/agendamentos")
    public ResponseEntity<List<Agendamentos>> getAgendamentosDoCliente(@PathVariable Long id) {
       try {
          List<Agendamentos> agendamentos = clienteService.listarAgendamentosPorCliente(id);
          return ResponseEntity.ok(agendamentos);
      } catch (RuntimeException e) {
         return ResponseEntity.notFound().build();
      } 
  }
    
    @PutMapping("/{id}/senha")
    public ResponseEntity<?> alterarSenha(@PathVariable Long id, @RequestBody Map<String, String> payload) {
    try {
        String senhaAntiga = payload.get("senhaAntiga");
        String novaSenha = payload.get("novaSenha");
        clienteService.alterarSenha(id, senhaAntiga, novaSenha);
        return ResponseEntity.ok("Senha alterada com sucesso!");
    } catch (RuntimeException e) {
       
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
    
  
    @PostMapping("/login")
     public ResponseEntity<?> login(@RequestBody Map<String, String> payload) {
      try {
        String email = payload.get("email");
        String senha = payload.get("senha");
        Cliente cliente = clienteService.fazerLogin(email, senha);
        return ResponseEntity.ok(cliente);
    } catch (RuntimeException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
}
