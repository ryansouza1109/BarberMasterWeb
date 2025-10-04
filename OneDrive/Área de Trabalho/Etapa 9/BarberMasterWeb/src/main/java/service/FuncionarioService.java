/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.barbermasterweb.service;

import br.com.senac.barbermasterweb.model.Funcionario;
import br.com.senac.barbermasterweb.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FuncionarioService {
     @Autowired
    private FuncionarioRepository funcionarioRepository;
     
     public Funcionario cadastrar(Funcionario novoFuncionario) {
    
    return funcionarioRepository.save(novoFuncionario);
}

    public Funcionario fazerLogin(String cpf, String senha) {
        Funcionario funcionario = funcionarioRepository.findByCPF(cpf)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado com o CPF informado."));


        if (!funcionario.getSenha().equals(senha)) {
            throw new RuntimeException("Senha inválida.");
        }
        
        return funcionario;
    }
}
