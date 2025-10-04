package br.com.senac.barbermasterweb.service;


import br.com.senac.barbermasterweb.model.Agendamentos;
import br.com.senac.barbermasterweb.model.Cliente;
import br.com.senac.barbermasterweb.repository.AgendamentosRepository;
import br.com.senac.barbermasterweb.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private AgendamentosRepository agendamentoRepository;
    
    public Cliente cadastrarNovoCliente(Cliente cliente) {
        
        return clienteRepository.save(cliente);
    }

   
    public Agendamentos agendarServico(Long clienteId, LocalDateTime dataHora, String descricao, String formaPagamento) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado!"));

        Agendamentos novoAgendamento = new Agendamentos(dataHora, descricao, formaPagamento, cliente);
        return agendamentoRepository.save(novoAgendamento);
    }

   
    public void cancelarAgendamento(Long agendamentoId) {
        if (!agendamentoRepository.existsById(agendamentoId)) {
            throw new RuntimeException("Agendamento não encontrado!");
        }
        agendamentoRepository.deleteById(agendamentoId);
    }

   
   public Cliente alterarSenha(Long clienteId, String senhaAntiga, String novaSenha) {
    Cliente cliente = clienteRepository.findById(clienteId)
            .orElseThrow(() -> new RuntimeException("Cliente não encontrado!"));

  
    if (!cliente.getSenha().equals(senhaAntiga)) {
        throw new RuntimeException("A senha antiga está incorreta.");
    }

    
    cliente.setSenha(novaSenha);
    return clienteRepository.save(cliente);
}
    
    
    public List<Agendamentos> listarAgendamentosPorCliente(Long clienteId) {
        if (!clienteRepository.existsById(clienteId)) {
            throw new RuntimeException("Cliente não encontrado!");
        }
        return agendamentoRepository.findByClienteId(clienteId);
    }
    
     public Cliente fazerLogin(String email, String senha) {
         Cliente cliente = clienteRepository.findByEmail(email)
         .orElseThrow(() -> new RuntimeException("E-mail não cadastrado."));
          if (!cliente.getSenha().equals(senha)) {
             throw new RuntimeException("Senha inválida.");
            } return cliente;
}
}
