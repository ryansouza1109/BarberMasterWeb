/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.barbermasterweb.service;


import br.com.senac.barbermasterweb.model.Produtos;
import br.com.senac.barbermasterweb.repository.ProdutosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutosRepository produtoRepository;

    public Produtos adicionarNovoProduto(String nome, double preco) {
        Produtos novoProduto = new Produtos(nome, preco);
        return produtoRepository.save(novoProduto);
    }

    public List<Produtos> listarTodosOsProdutos() {
        return produtoRepository.findAll();
    }
    
}
