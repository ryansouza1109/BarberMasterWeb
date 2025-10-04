/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.barbermasterweb.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.FetchType;
import java.time.LocalDateTime;

@Entity
@Table(name = "agendamentos")
public class Agendamentos {
    
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 

   
    private LocalDateTime dataHora;

    private String descricao;
    private String formaPagamento;

   
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id") 
    private Cliente cliente;

 
    public Agendamentos() {
    }

    public Agendamentos(LocalDateTime dataHora, String descricao, String formaPagamento, Cliente cliente) {
        this.dataHora = dataHora;
        this.descricao = descricao;
        this.formaPagamento = formaPagamento;
        this.cliente = cliente;
    }

 
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
