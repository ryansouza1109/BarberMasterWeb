/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.barbermasterweb.repository;

import br.com.senac.barbermasterweb.model.Financeiro;
import br.com.senac.barbermasterweb.model.Financeiro.TipoLancamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface FinanceiroRepository extends JpaRepository<Financeiro, Long> { 
    
    @Query("SELECT COALESCE(SUM(l.valor), 0.0) FROM Financeiro l WHERE l.tipo = :tipo AND l.data BETWEEN :inicio AND :fim")
    double sumByTipoAndDataBetween(@Param("tipo") TipoLancamento tipo, @Param("inicio") LocalDate inicio, @Param("fim") LocalDate fim);
    
    List<Financeiro> findAllByDataBetween(LocalDate inicio, LocalDate fim);
    
}
