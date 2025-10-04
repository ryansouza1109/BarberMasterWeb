/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.barbermasterweb.controller;

import br.com.senac.barbermasterweb.service.FuncionarioService;
import br.com.senac.barbermasterweb.model.Funcionario;
import br.com.senac.barbermasterweb.model.Barbeiro;
import br.com.senac.barbermasterweb.model.Gerente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/funcionarios")
public class FuncionarioController {
     @Autowired
    private FuncionarioService funcionarioService;

    // POST
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> payload) {
        try {
            String cpf = payload.get("login");
            String senha = payload.get("senha");
            Funcionario funcionario = funcionarioService.fazerLogin(cpf, senha);
            return ResponseEntity.ok(funcionario);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrar(@RequestBody Map<String, String> payload) {
       try {
           Funcionario novoFuncionario;
           String cargo = payload.get("cargo");

           String nome = payload.get("nome");
           String cpf = payload.get("cpf");
           String telefone = payload.get("telefone");
           String senha = payload.get("senha");
        
        // O formulário não tem campos para salário ou especialidade,
        // então usamos valores padrão.
        double salario = 0.0;
        String especialidade = "Geral";

        if ("Gerente".equalsIgnoreCase(cargo)) {
            novoFuncionario = new Gerente(nome, cpf, salario, senha, telefone);
        } else if ("Barbeiro".equalsIgnoreCase(cargo)) {
            novoFuncionario = new Barbeiro(nome, cpf, salario, senha, telefone, especialidade);
        } else {
            return ResponseEntity.badRequest().body("Cargo inválido.");
        }

        Funcionario funcionarioSalvo = funcionarioService.cadastrar(novoFuncionario);
        return ResponseEntity.ok(funcionarioSalvo);

    } catch (Exception e) {
        return ResponseEntity.badRequest().body("Erro ao cadastrar funcionário: " + e.getMessage());
    }
}
}
