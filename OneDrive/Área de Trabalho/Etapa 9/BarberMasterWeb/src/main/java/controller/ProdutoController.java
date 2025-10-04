/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.barbermasterweb.controller;

import br.com.senac.barbermasterweb.service.ProdutoService;
import br.com.senac.barbermasterweb.model.Produtos; // Corrigido para o nome da entidade no singular
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
      @Autowired
    private ProdutoService produtoService;

    // GET 
    @GetMapping
    public ResponseEntity<List<Produtos>> listarTodos() {
        return ResponseEntity.ok(produtoService.listarTodosOsProdutos());
    }

    // POST 
    @PostMapping
    public ResponseEntity<Produtos> adicionarProduto(@RequestBody Produtos produto) {
        return ResponseEntity.ok(produtoService.adicionarNovoProduto(produto.getNome(), produto.getPreco()));
    }
}
