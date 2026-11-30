/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

function carregarClientes() {

    fetch("ClienteServlet").then(response => {
            if (!response.ok) {
                throw new Error("Erro ao carregar clientes");
            }

            return response.text();
        }).then(dados => {
            document.getElementById("listaClientes").innerHTML = dados;
        }).catch(erro => {
            console.log(erro);
        });


}


function selecionarCliente(id) {

    fetch("ClienteServlet?acao=consultarById&id=" + id).then(response => {

            if (!response.ok) {
                throw new Error("Erro ao consultar cliente");
            }

            return response.text();

        }).then(dados => {

            let parser = new DOMParser();

            let documento = parser.parseFromString(dados, "text/html");

            if (!documento.getElementById("clienteConsultado")) {
                throw new Error("Cliente não encontrado");
            }

            document.getElementById("idCliente").value =
                documento.getElementById("retornoId").textContent;

            document.getElementById("nomeCliente").value =
                documento.getElementById("retornoNome").textContent;

            document.getElementById("cpfCliente").value =
                documento.getElementById("retornoCpf").textContent;

            document.getElementById("emailCliente").value =
                documento.getElementById("retornoEmail").textContent;

            document.getElementById("telefoneCliente").value =
                documento.getElementById("retornoTelefone").textContent;

        }).catch(erro => {
            console.log(erro);
        });
    }
        
    function cadastrarCliente() {

        let nome = document.getElementById("nomeCliente").value;
        let cpf = document.getElementById("cpfCliente").value;
        let email = document.getElementById("emailCliente").value;
        let telefone = document.getElementById("telefoneCliente").value;

        if (nome.trim() === "" || cpf.trim() === "" ||
            email.trim() === "" || telefone.trim() === "") {

            alert("Preencha todos os campos!");
            return;
        }

        let dados = new URLSearchParams();

        dados.append("acao", "cadastrar");
        dados.append("nome", nome);
        dados.append("cpf", cpf);
        dados.append("email", email);
        dados.append("telefone", telefone);

        fetch("ClienteServlet", {
            method: "POST",
            body: dados
        }).then(async response => {

            let mensagem = await response.text();

            if (!response.ok) {
                throw new Error(mensagem.trim());
            }

            return mensagem;
        })
        .then(mensagem => {
            alert(mensagem.trim());
             carregarClientes();
            carregarClientesSelect();
            limparCamposCliente();
             

        })
        .catch(erro => {
            alert(erro.message);
        });
    }
    
    function limparCamposCliente() {

        document.getElementById("idCliente").value = "";
        document.getElementById("nomeCliente").value = "";
        document.getElementById("cpfCliente").value = "";
        document.getElementById("emailCliente").value = "";
        document.getElementById("telefoneCliente").value = "";

    }
    
    function atualizarCliente() {

    let id = document.getElementById("idCliente").value;
    let nome = document.getElementById("nomeCliente").value;
    let cpf = document.getElementById("cpfCliente").value;
    let email = document.getElementById("emailCliente").value;
    let telefone = document.getElementById("telefoneCliente").value;

    if (id === "") {
        alert("Selecione um cliente!");
        return;
    }

    if (nome.trim() === "" || cpf.trim() === "" ||
        email.trim() === "" || telefone.trim() === "") {

        alert("Preencha todos os campos!");
        return;
    }

    let dados = new URLSearchParams();

    dados.append("acao", "atualizar");
    dados.append("id", id);
    dados.append("nome", nome);
    dados.append("cpf", cpf);
    dados.append("email", email);
    dados.append("telefone", telefone);

    fetch("ClienteServlet", {
        method: "POST",
        body: dados
    }).then(async response => {

        let mensagem = await response.text();

        if (!response.ok) {
            throw new Error(mensagem.trim());
        }

        return mensagem;
    })

    .then(mensagem => {

        alert(mensagem.trim());

        carregarClientes();
        carregarClientesSelect();
        limparCamposCliente();

    })
    .catch(erro => {

        alert(erro.message);

    });
}

function excluirCliente() {

    let id = document.getElementById("idCliente").value;

    if (id === "") {
        alert("Selecione um cliente!");
        return;
    }

    if (!confirm("Deseja realmente excluir este cliente?")) {
        return;
    }

    let dados = new URLSearchParams();

    dados.append("acao", "excluir");
    dados.append("id", id);

    fetch("ClienteServlet", {
        method: "POST",
        body: dados
    })
    .then(response => {

        if (!response.ok) {
            throw new Error("Erro ao excluir cliente");
        }

        return response.text();

    })
    .then(mensagem => {

        alert(mensagem.trim());

       carregarClientes();
        carregarClientesSelect();
        limparCamposCliente();

    })
    .catch(erro => {

        alert(erro.message);

    });
}

function cadastrarServico() {

    let nome = document.getElementById("nomeServico").value;
    let descricao = document.getElementById("descricaoServico").value;
    let preco = document.getElementById("precoServico").value;

    if (nome.trim() === "" || descricao.trim() === "" ||
        preco.trim() === "") {

        alert("Preencha todos os campos!");
        return;
    }

    if (Number(preco) < 0) {
        alert("O preço não pode ser negativo!");
        return;
    }

    let dados = new URLSearchParams();

    dados.append("acao", "cadastrar");
    dados.append("nome", nome);
    dados.append("descricao", descricao);
    dados.append("preco", preco);

    fetch("TipoServicoServlet", {
        method: "POST",
        body: dados
    })
    .then(async response => {

        let mensagem = await response.text();

        if (!response.ok) {
            throw new Error(mensagem.trim());
        }

        return mensagem;
    })
    .then(mensagem => {

        alert(mensagem.trim());

        carregarServicos();
        limparCamposServico();

    })
    .catch(erro => {

        alert(erro.message);

    });
}

function limparCamposServico() {

    document.getElementById("nomeServico").value = "";
    document.getElementById("descricaoServico").value = "";
    document.getElementById("precoServico").value = "";

}

function carregarServicos() {

    fetch("TipoServicoServlet")
        .then(response => {

            if (!response.ok) {
                throw new Error("Erro ao carregar serviços");
            }

            return response.text();

        })
        .then(dados => {

            document.getElementById("servicoAgenda").innerHTML = dados;

        })
        .catch(erro => {

            console.log(erro);

        });
    }
        
        function carregarClientesSelect() {

        fetch("ClienteServlet?acao=listarSelect")
            .then(response => {

                if (!response.ok) {
                    throw new Error("Erro ao carregar clientes");
                }

                return response.text();

            })
            .then(dados => {

                document.getElementById("proprietario").innerHTML = dados;
                document.getElementById("clienteAgenda").innerHTML = dados;

                carregarVeiculos();

            })
            .catch(erro => {

                console.log(erro);

            });
    }
    
    function carregarVeiculos() {

    let idCliente = document.getElementById("clienteAgenda").value;
    let seletor = document.getElementById("veiculoAgenda");

    seletor.innerHTML = '<option value="">Selecione um veículo</option>';

    if (idCliente === "") {
        return;
    }

    fetch("VeiculoServlet?acao=listarPorCliente&idCliente=" + idCliente).then(response => {

                    if (!response.ok) {
                        throw new Error("Erro ao carregar veículos");
                    }

                    return response.text();

                })
                .then(dados => {

                    if (document.getElementById("clienteAgenda").value === idCliente) {
                        seletor.innerHTML = dados;
                    }

                })
                .catch(erro => {

                    console.log(erro);

                });
        }
        
        function cadastrarVeiculo() {

        let placa = document.getElementById("placaVeiculo").value;
        let tipo = document.getElementById("tipoVeiculo").value;
        let idCliente = document.getElementById("proprietario").value;

        if (placa.trim() === "" || tipo === "" || idCliente === "") {

            alert("Preencha todos os campos!");
            return;
        }

        let dados = new URLSearchParams();

        dados.append("acao", "cadastrar");
        dados.append("placa", placa);
        dados.append("tipo", tipo);
        dados.append("idCliente", idCliente);

        fetch("VeiculoServlet", {
            method: "POST",
            body: dados
        })
        .then(response => {

            if (!response.ok) {
                throw new Error("Erro ao cadastrar veículo: " + response.status);
            }

            return response.text();

        })
        .then(mensagem => {

            alert(mensagem.trim());

            carregarVeiculos();
            limparCamposVeiculo();

        })
        .catch(erro => {

            alert(erro.message);

        });
    }
    
    function limparCamposVeiculo() {

        document.getElementById("placaVeiculo").value = "";
        document.getElementById("tipoVeiculo").value = "";
        document.getElementById("proprietario").value = "";

    }
    
    
    function carregarHorarios() {

            let data = document.getElementById("dataAgenda").value;
            let seletor = document.getElementById("horarioAgenda");

            seletor.innerHTML = '<option value="">Selecione um horário</option>';

            if (data === "") {
                return;
            }

            fetch("AgendamentoServlet?acao=listarHorarios&data=" + data)

                .then(response => {

                    if (!response.ok) {
                        throw new Error("Erro ao carregar horários");
                    }

                    return response.text();
                })

                .then(dados => {

                    if (document.getElementById("dataAgenda").value === data) {
                        seletor.innerHTML = dados;
                    }

                })

                .catch(erro => {
                    console.log(erro);
                });
        }

        function carregarAgendamentos() {

        fetch("AgendamentoServlet")

            .then(response => {

                if (!response.ok) {
                    throw new Error("Erro ao carregar agendamentos");
                }

                return response.text();
            })

            .then(dados => {

                document.getElementById("listaAgendamentos").innerHTML = dados;

            })

            .catch(erro => {
                console.log(erro);
            });
    }
    
    function agendar() {

        let idCliente = document.getElementById("clienteAgenda").value;
        let servico = document.getElementById("servicoAgenda").value;
        let data = document.getElementById("dataAgenda").value;
        let horario = document.getElementById("horarioAgenda").value;
        let placa = document.getElementById("veiculoAgenda").value;

        if (idCliente === "" || servico === "" ||
            data === "" || horario === "" || placa === "") {

            alert("Preencha todos os campos!");
            return;
        }

        let dados = new URLSearchParams();

        dados.append("acao", "agendar");
        dados.append("idCliente", idCliente);
        dados.append("servico", servico);
        dados.append("data", data);
        dados.append("horario", horario);
        dados.append("placa", placa);

        fetch("AgendamentoServlet", {

            method: "POST",
            body: dados

        }).then(async response => {

            let mensagem = await response.text();

            if (!response.ok) {
                throw new Error(mensagem.trim());
            }

            return mensagem;
            })

            .then(mensagem => {

                alert(mensagem.trim());

                carregarAgendamentos();
                limparCamposAgendamento();

            })

            .catch(erro => {
                alert(erro.message);
            });
    }
    
    function limparCamposAgendamento() {

        document.getElementById("clienteAgenda").value = "";
        document.getElementById("servicoAgenda").value = "";
        document.getElementById("dataAgenda").value = "";

        carregarHorarios();
        carregarVeiculos();
    }
    
    function selecionarAgendamento(id) {

        document.getElementById("idAgendamento").value = id;

    }
    
    function alterarStatus() {

        let id = document.getElementById("idAgendamento").value;
        let status = document.getElementById("statusAgenda").value;

        if (id === "") {

            alert("Selecione um agendamento!");
            return;
        }

        let dados = new URLSearchParams();

        dados.append("acao", "alterarStatus");
        dados.append("id", id);
        dados.append("status", status);

        fetch("AgendamentoServlet", {

            method: "POST",
            body: dados

        })

            .then(response => {

                if (!response.ok) {
                    throw new Error("Erro ao alterar status: " + response.status);
                }

                return response.text();
            })

            .then(mensagem => {

                alert(mensagem.trim());

                carregarAgendamentos();
                carregarHorarios();

                document.getElementById("idAgendamento").value = "";

            })

            .catch(erro => {
                alert(erro.message);
            });
    }
    
    function configurarDatas() {

        let hoje = new Date();

        let limite = new Date();
        limite.setDate(limite.getDate() + 29);

        let campo = document.getElementById("dataAgenda");

        campo.min = formatarData(hoje);
        campo.max = formatarData(limite);
    }
    
    function formatarData(data) {

        let ano = data.getFullYear();

        let mes = String(data.getMonth() + 1).padStart(2, "0");

        let dia = String(data.getDate()).padStart(2, "0");

        return ano + "-" + mes + "-" + dia;
    }
        
        document.addEventListener("DOMContentLoaded", carregarClientes);
        document.addEventListener("DOMContentLoaded", carregarServicos);
        document.addEventListener("DOMContentLoaded", carregarClientesSelect);
        document.addEventListener("DOMContentLoaded", carregarAgendamentos);
        document.addEventListener("DOMContentLoaded", configurarDatas);





