
document.addEventListener("DOMContentLoaded", () => {
    
    const btnProfissional = document.getElementById("btnProfissional");
    const btnCliente = document.getElementById("btnCliente");

    if (btnProfissional) {
        btnProfissional.addEventListener("click", () => {
           
            window.location.href = "/login-profissional";
        });
    }

    if (btnCliente) {
        btnCliente.addEventListener("click", () => {
            
            window.location.href = "/login-cliente";
        });
    }
});

// Bloco de código para a página de Cadastro de Cliente
const formLoginCliente = document.getElementById('formLoginCliente');

if (formLoginCliente) {
    formLoginCliente.addEventListener('submit', async (e) => {
        e.preventDefault(); 

       
        const nome = document.getElementById('nomeCliente').value;
        const telefone = document.getElementById('telefoneCliente').value;
        const email = document.getElementById('emailCliente').value;
        const senha = document.getElementById('senhaCliente').value;
        const confirmarSenha = document.getElementById('confirmarSenhaCliente').value;

      
        if (senha !== confirmarSenha) {
            alert('As senhas não coincidem.');
            return;
        }
        if (!nome || !telefone || !email || !senha) {
            alert('Por favor, preencha todos os campos.');
            return;
        }

      
        const clienteData = {
            nome: nome,
            telefone: telefone,
            email: email,
            senha: senha
        };

       
        try {
            const response = await fetch('/api/clientes/cadastrar', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(clienteData)
            });

            if (response.ok) {
                const novoCliente = await response.json();
                 sessionStorage.setItem('clienteLogado', JSON.stringify(novoCliente));
                alert('Cadastro realizado com sucesso!');
             
                window.location.href = '/escolha-cliente';
            } else {
                // Trata erros vindos do servidor
                const errorText = await response.text();
                alert('Erro no cadastro: ' + errorText);
            }
        } catch (error) {
            console.error('Erro de rede:', error);
            alert('Não foi possível se conectar ao servidor. Tente novamente mais tarde.');
        }
    });
}

// Bloco de código para a página de Cadastro de Profissional
const formLoginProfissional = document.getElementById('formLoginProfissional');

if (formLoginProfissional) {
    formLoginProfissional.addEventListener('submit', async (e) => {
        e.preventDefault();

     
        const nome = document.getElementById('nome').value;
        const cpf = document.getElementById('cpf').value;
        const telefone = document.getElementById('telefone').value;
        const senha = document.getElementById('senha').value;
        const confirmarSenha = document.getElementById('confirmarSenha').value;
        const cargo = document.getElementById('cargo').value;

       
        if (senha !== confirmarSenha) {
            alert('As senhas não coincidem.');
            return;
        }
        if (!nome || !cpf || !telefone || !senha || !cargo) {
            alert('Por favor, preencha todos os campos.');
            return;
        }

       
        const funcionarioData = {
            nome,
            cpf,
            telefone,
            senha,
            cargo
        };

      
        try {
            const response = await fetch('/api/funcionarios/cadastrar', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(funcionarioData)
            });

            if (response.ok) {
                const novoFuncionario = await response.json();
                console.log('Profissional cadastrado:', novoFuncionario);
                alert('Cadastro de profissional realizado com sucesso!');
              
                window.location.href = '/escolha-gerente';
            } else {
                const errorText = await response.text();
                alert('Erro no cadastro: ' + errorText);
            }
        } catch (error) {
            console.error('Erro de rede:', error);
            alert('Não foi possível se conectar ao servidor.');
        }
    });
}

// Bloco de código para a página de Agendamento
const formAgendamento = document.getElementById('formAgendamento');

if (formAgendamento) {
    
    const clienteLogado = JSON.parse(sessionStorage.getItem('clienteLogado'));

    
    if (!clienteLogado) {
        alert('Você precisa estar logado para fazer um agendamento.');
        window.location.href = '/login-cliente';
    } else {
        formAgendamento.addEventListener('submit', async (e) => {
            e.preventDefault();

         
            const data = document.getElementById('data').value;
            const horario = document.getElementById('horario').value;
            const descricao = document.getElementById('descricao').value;
            const formaPagamento = document.getElementById('pagamento').value;

          
            const dataHora = `${data}T${horario}:00`;

            const agendamentoData = {
                dataHora,
                descricao,
                formaPagamento
            };

         
            try {
                const response = await fetch(`/api/clientes/${clienteLogado.id}/agendamentos`, {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify(agendamentoData)
                });

                if (response.ok) {
                    alert('Agendamento realizado com sucesso!');
                    window.location.href = '/escolha-cliente';
                } else {
                    const errorText = await response.text();
                    alert('Erro ao agendar: ' + errorText);
                }
            } catch (error) {
                console.error('Erro de rede:', error);
                alert('Não foi possível se conectar ao servidor.');
            }
        });
    }
}

// Bloco de código para a página de Cancelar Agendamento
const formCancelar = document.getElementById('formCancelar');

if (formCancelar) {
    const clienteLogado = JSON.parse(sessionStorage.getItem('clienteLogado'));

    if (!clienteLogado) {
        alert('Você precisa estar logado para cancelar um agendamento.');
        window.location.href = '/login-cliente';
    } else {
        formCancelar.addEventListener('submit', async (e) => {
            e.preventDefault();

            const dataInput = document.getElementById('data').value;
            const horaInput = document.getElementById('hora').value;

            try {
              
                const response = await fetch(`/api/clientes/${clienteLogado.id}/agendamentos`);
                if (!response.ok) throw new Error('Não foi possível buscar seus agendamentos.');
                
                const agendamentos = await response.json();

              
                const agendamentoParaCancelar = agendamentos.find(agendamento => {
           
                    const dataHoraAgendamento = new Date(agendamento.dataHora);
                    const dataAgendamento = dataHoraAgendamento.toISOString().split('T')[0];
                    const horaAgendamento = dataHoraAgendamento.toTimeString().substring(0, 5);
                    
                    return dataAgendamento === dataInput && horaAgendamento === horaInput;
                });

           
                if (agendamentoParaCancelar) {
                    const deleteResponse = await fetch(`/api/clientes/agendamentos/${agendamentoParaCancelar.id}`, {
                        method: 'DELETE'
                    });

                    if (deleteResponse.ok) {
                        alert('Agendamento cancelado com sucesso!');
                        window.location.href = '/escolha-cliente';
                    } else {
                        const errorText = await deleteResponse.text();
                        alert('Erro ao cancelar: ' + errorText);
                    }
                } else {
                    alert('Nenhum agendamento encontrado com essa data e hora.');
                }

            } catch (error) {
                console.error('Erro no processo de cancelamento:', error);
                alert('Ocorreu um erro. Tente novamente.');
            }
        });
    }
}

// Bloco de código para a página de Alterar Senha
const formAlterarSenha = document.getElementById('formAlterarSenha');

if (formAlterarSenha) {
    const clienteLogado = JSON.parse(sessionStorage.getItem('clienteLogado'));

    if (!clienteLogado) {
        alert('Você precisa estar logado para alterar a senha.');
        window.location.href = '/login-cliente';
    } else {
        formAlterarSenha.addEventListener('submit', async (e) => {
            e.preventDefault();
     
            const senhaAntiga = document.getElementById('senhaAntiga').value;
            const novaSenha = document.getElementById('novaSenha').value;
I
            const passwordData = {
                senhaAntiga,
                novaSenha
            };

            try {
                const response = await fetch(`/api/clientes/${clienteLogado.id}/senha`, {
                    method: 'PUT',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify(passwordData)
                });

                const responseText = await response.text();

                if (response.ok) {
                    alert(responseText); 
                    window.location.href = '/escolha-cliente';
                } else {
                    alert('Erro: ' + responseText);
                }
            } catch (error) {
                console.error('Erro de rede:', error);
                alert('Não foi possível se conectar ao servidor.');
            }
        });
    }
}

// Bloco de código para a página de Adicionar Produto
const formProduto = document.getElementById('formProduto');

if (formProduto) {
    formProduto.addEventListener('submit', async (e) => {
        e.preventDefault();

        const nome = document.getElementById('nome').value;
        const preco = parseFloat(document.getElementById('preco').value);

        if (!nome || isNaN(preco) || preco <= 0) {
            alert("Por favor, preencha o nome e um preço válido.");
            return;
        }

        const produtoData = {
            nome: nome,
            preco: preco
        };

        try {
            const response = await fetch('/api/produtos', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(produtoData)
            });

            if (response.ok) {
                alert('Produto adicionado com sucesso!');
                formProduto.reset();
                window.location.href = '/comprar-produto';
            } else {
                const errorText = await response.text();
                alert('Erro ao adicionar produto: ' + errorText);
            }

        } catch (error) {
            console.error('Erro de rede:', error);
            alert('Não foi possível se conectar ao servidor.');
        }
    });
}

// Bloco de código para a página de Comprar Produto
const tabelaProdutos = document.getElementById('tabelaProdutos');

if (tabelaProdutos) {
    let listaDeProdutos = []; 

    async function carregarProdutos() {
        try {
            const response = await fetch('/api/produtos');
            if (!response.ok) throw new Error('Erro ao buscar produtos.');

            listaDeProdutos = await response.json();
            tabelaProdutos.innerHTML = ''; 

            if (listaDeProdutos.length === 0) {
                tabelaProdutos.innerHTML = '<tr><td colspan="3" class="text-center text-muted">Nenhum produto cadastrado.</td></tr>';
                return;
            }

            listaDeProdutos.forEach(produto => {
                const row = `
                    <tr>
                        <td><input type="checkbox" class="form-check-input" value="${produto.id}"></td>
                        <td>${produto.nome}</td>
                        <td>R$ ${produto.preco.toFixed(2).replace('.', ',')}</td>
                    </tr>
                `;
                tabelaProdutos.innerHTML += row;
            });

        } catch (error) {
            console.error('Erro:', error);
            tabelaProdutos.innerHTML = '<tr><td colspan="3" class="text-center text-danger">Falha ao carregar produtos.</td></tr>';
        }
    }

    carregarProdutos();
r
    const btnComprar = document.getElementById('btnComprar');
    btnComprar.addEventListener('click', async () => {
        const checkboxes = document.querySelectorAll("#tabelaProdutos input[type='checkbox']:checked");
        if (checkboxes.length === 0) {
            alert("Selecione ao menos um produto para comprar!");
            return;
        }

        const promessasDeCompra = [];

        checkboxes.forEach(chk => {
            const produtoId = chk.value;

            const produtoComprado = listaDeProdutos.find(p => p.id == produtoId);

            if (produtoComprado) {
                const vendaData = {
                    descricao: `Venda de ${produtoComprado.nome}`,
                    valor: produtoComprado.preco
                };

                const promessa = fetch('/api/financeiro/receitas', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify(vendaData)
                });
                promessasDeCompra.push(promessa);
            }
        });

        try {

            await Promise.all(promessasDeCompra);
            alert('Compra realizada com sucesso e registrada no financeiro!');
            window.location.href = '/escolha-cliente';
        } catch (error) {
            console.error('Erro ao registrar a compra:', error);
            alert('Ocorreu um erro ao finalizar a compra.');
        }
    });
}
// Bloco de código para a página de Relatório Financeiro
const financeCard = document.querySelector('.finance-card');

if (financeCard) {
    const lucroEl = document.getElementById("lucro");
    const gastosEl = document.getElementById("gastos");
    const saldoEl = document.getElementById("saldo");
    const btnZerar = document.getElementById("btnZerar");

    async function carregarRelatorio() {
        try {
            const response = await fetch('/api/financeiro/relatorio-mensal');
            if (!response.ok) throw new Error('Falha ao buscar dados financeiros.');
            
            const data = await response.json();
            
            lucroEl.innerText = data.lucro.toFixed(2).replace(".", ",");
            gastosEl.innerText = data.gastos.toFixed(2).replace(".", ",");
            saldoEl.innerText = data.saldo.toFixed(2).replace(".", ",");

        } catch (error) {
            console.error('Erro:', error);
            alert('Não foi possível carregar os dados do relatório.');
        }
    }

    carregarRelatorio();

    btnZerar.addEventListener("click", async () => {
        if (!confirm('Tem certeza que deseja fechar o relatório do mês? Esta ação não pode ser desfeita.')) {
            return;
        }

        try {
            const response = await fetch('/api/financeiro/fechar-mes', {
                method: 'POST'
            });

            const responseText = await response.text();
            
            if (response.ok) {
                alert(responseText);
                carregarRelatorio(); 
            } else {
                alert('Erro: ' + responseText);
            }
        } catch (error) {
            console.error('Erro:', error);
            alert('Não foi possível se conectar ao servidor para fechar o relatório.');
        }
    });
}

// Bloco de código para a página de Relatório Mensal (somente leitura)
const reportCard = document.querySelector('.report-card');

if (reportCard) {
    const lucroEl = document.getElementById("lucroMensal");
    const gastosEl = document.getElementById("gastosMensal");
    const saldoEl = document.getElementById("saldoMensal");

 
    async function carregarRelatorio() {
        try {
            const response = await fetch('/api/financeiro/relatorio-mensal');
            if (!response.ok) throw new Error('Falha ao buscar dados financeiros.');
            
            const data = await response.json();
            
            lucroEl.innerText = data.lucro.toFixed(2).replace(".", ",");
            gastosEl.innerText = data.gastos.toFixed(2).replace(".", ",");
            saldoEl.innerText = data.saldo.toFixed(2).replace(".", ",");

        } catch (error) {
            console.error('Erro:', error);
            alert('Não foi possível carregar os dados do relatório.');
        }
    }

    carregarRelatorio();
}

// Bloco de código para a página Adicionar Gasto
const formGasto = document.getElementById('formGasto');

if (formGasto) {
    formGasto.addEventListener('submit', async (e) => {
        e.preventDefault();

        const valor = parseFloat(document.getElementById('valorGasto').value);
        const descricao = document.getElementById('descricaoGasto').value;

        if (!descricao || isNaN(valor) || valor <= 0) {
            alert("Preencha a descrição e um valor de gasto válido!");
            return;
        }

        const gastoData = {
            descricao,
            valor
        };

        try {
            const response = await fetch('/api/financeiro/despesas', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(gastoData)
            });

            if (response.ok) {
                alert('Gasto adicionado com sucesso!');
                window.location.href = '/relatorio-financeiro'; 
            } else {
                const errorText = await response.text();
                alert('Erro ao adicionar gasto: ' + errorText);
            }
        } catch (error) {
            console.error('Erro de rede:', error);
            alert('Não foi possível se conectar ao servidor.');
        }
    });
}

// Bloco de código para a página Adicionar Lucro
const formLucro = document.getElementById('formLucro');

if (formLucro) {
    formLucro.addEventListener('submit', async (e) => {
        e.preventDefault();

        const descricao = document.getElementById('descricaoLucro').value;
        const valor = parseFloat(document.getElementById('valorLucro').value);

        if (!descricao || isNaN(valor) || valor <= 0) {
            alert("Preencha a descrição e um valor de lucro válido!");
            return;
        }

        const lucroData = {
            descricao,
            valor
        };

        try {
            const response = await fetch('/api/financeiro/receitas', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(lucroData)
            });

            if (response.ok) {
                alert('Lucro adicionado com sucesso!');
                window.location.href = '/relatorio-financeiro'; 
            } else {
                const errorText = await response.text();
                alert('Erro ao adicionar lucro: ' + errorText);
            }
        } catch (error) {
            console.error('Erro de rede:', error);
            alert('Não foi possível se conectar ao servidor.');
        }
    });
}
const formLogin = document.getElementById('formLogin');

if (formLogin) {
    formLogin.addEventListener('submit', async (e) => {
        e.preventDefault();

        const cpf = document.getElementById('cpf').value;
        const senha = document.getElementById('senha').value;

        if (!cpf || !senha) {
            alert('Por favor, preencha o CPF e a senha.');
            return;
        }

        const loginData = {
            login: cpf, 
            senha: senha
        };

        try {
            const response = await fetch('/api/funcionarios/login', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(loginData)
            });
            
            if (response.ok) {
                const funcionario = await response.json();
                sessionStorage.setItem('profissionalLogado', JSON.stringify(funcionario));
                
                alert('Login realizado com sucesso!');
                window.location.href = '/escolha-gerente'; 
            } else {
                const errorText = await response.text();
                alert('Erro no login: ' + errorText);
            }

        } catch (error) {
            console.error('Erro de rede:', error);
            alert('Não foi possível se conectar ao servidor.');
        }
    });
}

// Bloco de código para a página de Login de Cliente (Entrar)
const formLoginClienteEntrar = document.getElementById('formLoginClienteEntrar');

if (formLoginClienteEntrar) {
    formLoginClienteEntrar.addEventListener('submit', async (e) => {
        e.preventDefault();

        const email = document.getElementById('email').value;
        const senha = document.getElementById('senha').value;

        if (!email || !senha) {
            alert('Por favor, preencha o e-mail e a senha.');
            return;
        }

        const loginData = { email, senha };

        try {
            const response = await fetch('/api/clientes/login', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(loginData)
            });

            if (response.ok) {
                const cliente = await response.json();
                sessionStorage.setItem('clienteLogado', JSON.stringify(cliente));
                alert('Login realizado com sucesso!');
                window.location.href = '/escolha-cliente';
            } else {
                const errorText = await response.text();
                alert('Erro no login: ' + errorText);
            }
        } catch (error) {
            console.error('Erro de rede:', error);
            alert('Não foi possível se conectar ao servidor.');
        }
    });
}


