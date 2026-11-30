/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.ArrayList;

import model.Agendamento;
import model.Cliente;
import model.TipoServico;
import model.Veiculo;
import model.Status;

import modelo.dao.AgendamentoDAO;

/**
 *
 * @author Evelyn
 */
@WebServlet(name = "AgendamentoService",urlPatterns = {"/AgendamentoServlet"})
public class AgendamentoService extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException {

    request.setCharacterEncoding("UTF-8");
    response.setContentType("text/html;charset=UTF-8");

    String acao = request.getParameter("acao");

    AgendamentoDAO adao = new AgendamentoDAO();
    Agendamento a = new Agendamento();

    try {

        if ("agendar".equals(acao)) {

            int idCliente = Integer.parseInt(request.getParameter("idCliente"));

            String nomeServico = request.getParameter("servico");
            String placa = request.getParameter("placa");

            LocalDate data = LocalDate.parse(request.getParameter("data"));
            LocalTime horario = LocalTime.parse( request.getParameter("horario"));
            
            LocalDateTime dataHora = LocalDateTime.of(data, horario);
            if (!dataHora.isAfter(LocalDateTime.now())) {

                request.setAttribute("message", "A data e o horário devem ser futuros!");

                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

                request.getRequestDispatcher("/jsp/erro.jsp")
                       .forward(request, response);

                return;
            }else if (data.isAfter(LocalDate.now().plusDays(29))) {

                request.setAttribute("message", "Agendamento fora do período permitido!");

                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

                request.getRequestDispatcher("/jsp/erro.jsp")
                       .forward(request, response);

                return;
            } else if (horario.isBefore(LocalTime.of(8, 0))
                    || horario.isAfter(LocalTime.of(18, 0))) {

                request.setAttribute("message", "Horário fora do período de funcionamento!");

                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

                request.getRequestDispatcher("/jsp/erro.jsp").forward(request, response);

                return;
            }else if (horario.getMinute() % 30 != 0
                        || horario.getSecond() != 0
                        || horario.getNano() != 0) {

                    request.setAttribute("message", "Horário de agendamento inválido!");

                    response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

                    request.getRequestDispatcher("/jsp/erro.jsp")
                           .forward(request, response);

                    return;
                }


            Cliente cliente = new Cliente();
            cliente.setId(idCliente);

            TipoServico servico = new TipoServico();
            servico.setNome(nomeServico);

            Veiculo veiculo = new Veiculo();
            veiculo.setPlaca(placa);

            a.setCliente(cliente);
            a.setTipoServico(servico);
            a.setVeiculo(veiculo);
            a.setDataHora(LocalDateTime.of(data, horario));
            a.setStatus(Status.pendente);

            adao.agendar(a);

            request.setAttribute(
                "message", "Agendamento realizado com sucesso!"
            );

            request.getRequestDispatcher("/jsp/resultado.jsp").forward(request, response);

            return;

        } else if ("alterarStatus".equals(acao)) {

            int id = Integer.parseInt(
                request.getParameter("id")
            );

            String status = request.getParameter("status");

            if (!"concluido".equals(status) &&
                !"cancelado".equals(status)) {

                throw new IllegalArgumentException(
                    "Status inválido!"
                );
            }

            a.setId(id);
            a.setStatus(Status.valueOf(status));

            adao.alterarStatus(a);

            request.setAttribute(
                "message", "Status alterado com sucesso!"
            );

            request.getRequestDispatcher("/jsp/resultado.jsp").forward(request, response);

            return;
        } else if ("listarHorarios".equals(acao)) {

            LocalDate data = LocalDate.parse(
                request.getParameter("data")
            );

            List<LocalTime> ocupados = adao.obterHorariosOcupados(data);

            List<LocalTime> disponiveis = new ArrayList<>();

            LocalTime inicio = LocalTime.of(8, 0);
            LocalTime fim = LocalTime.of(18, 0);

           while (!inicio.isAfter(fim)) {

                LocalDateTime dataHora = LocalDateTime.of(data, inicio);

                if (!ocupados.contains(inicio)
                        && dataHora.isAfter(LocalDateTime.now())) {

                    disponiveis.add(inicio);
                }

                inicio = inicio.plusMinutes(30);
            }

            request.setAttribute("disponiveis", disponiveis);

            request.getRequestDispatcher("/jsp/horarios.jsp").forward(request, response);

            return;
        }

        List<Agendamento> retorno = adao.listarTodos();

        request.setAttribute("retorno", retorno);

        request.getRequestDispatcher("/jsp/agendamentos.jsp").forward(request, response);

    } catch (ClassNotFoundException | SQLException |
             IllegalArgumentException |
             java.time.DateTimeException ex) {

        response.setStatus(
            HttpServletResponse.SC_INTERNAL_SERVER_ERROR
        );

        ex.printStackTrace();

        request.setAttribute(
            "message", "Erro ao realizar operação com agendamento!"
        );

        request.getRequestDispatcher("/jsp/erro.jsp").forward(request, response);
    }

    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
