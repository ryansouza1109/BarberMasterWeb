/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.barbermasterweb.model;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity

@DiscriminatorValue("Barbeiro")
public class Barbeiro extends Funcionario {
    
    private String especialidade;

  
    public Barbeiro() {
        super();
    }

    public Barbeiro(String nome, String CPF, double salario, String senha, String telefone, String especialidade) {
        
       
        super(nome, CPF, salario, senha, telefone);
        this.especialidade = especialidade;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
}