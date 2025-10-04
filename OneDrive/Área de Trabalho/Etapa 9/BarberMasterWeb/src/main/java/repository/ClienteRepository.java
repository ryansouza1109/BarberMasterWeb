/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.barbermasterweb.repository;

import br.com.senac.barbermasterweb.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
    // O Spring Data JPA entende o nome do método e cria a query automaticamente.
    // Este método buscará um cliente pelo email, útil para login.
    Optional<Cliente> findByEmail(String email);
}
