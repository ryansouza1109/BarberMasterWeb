/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.barbermasterweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    
    @GetMapping("/")  
    public String home() {
        return "telainicial"; 
    }

    @GetMapping("/login-cliente")
    public String loginCliente() {
        return "logincliente"; 
    }

    @GetMapping("/login-profissional")
    public String loginProfissional() {
        return "loginprofissional"; 
    }

    @GetMapping("/escolha-cliente")
    public String escolhaCliente() {
        return "escolhacliente";
    }

    @GetMapping("/escolha-gerente")
    public String escolhaGerente() {
        return "escolhagerente";
    }

    @GetMapping("/agendamento")
    public String agendamento() {
        return "agendamento";
    }

    @GetMapping("/cancelar-agendamento")
    public String cancelarAgendamento() {
        return "cancelaragendamento";
    }
    
    @GetMapping("/mudar-senha")
    public String mudarSenha() {
        return "mudarsenha";
    }
    
    @GetMapping("/comprar-produto")
    public String comprarProduto() {
        return "comprarproduto";
    }

    @GetMapping("/adicionar-produto")
    public String adicionarProduto() {
        return "adicionarproduto";
    }
    
    @GetMapping("/relatorio-financeiro")
    public String relatorioFinanceiro() {
        return "relatoriofinanceiro";
    }
    
    @GetMapping("/relatorio-mensal")
    public String relatorioMensal() {
        return "relatoriomensal";
    }

    @GetMapping("/adicionar-lucro")
    public String adicionarLucro() {
        return "adicionarlucro";
    }
    
    @GetMapping("/adicionar-gasto")
    public String adicionarGasto() {
        return "adicionargasto";
    }
    
    @GetMapping("/login")
    public String login() {
        return "login";
    }     
    
    @GetMapping("/login-cliente-entrar")
    public String loginClienteEntrar() {
       return "logincliente-entrar";
}
}