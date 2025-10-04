/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.barbermasterweb.model;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;

@Entity

@DiscriminatorValue("Gerente")
public class Gerente extends Funcionario {

   
    public Gerente() {
        super();
    }

 
    public Gerente(String nome, String CPF, double salario, String senha, String telefone) {
        super(nome, CPF, salario, senha, telefone);
    }

   
}
