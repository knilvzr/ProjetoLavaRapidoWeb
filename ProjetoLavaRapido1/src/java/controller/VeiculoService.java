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
import model.Veiculo;
import model.Cliente;
import model.TipoVeiculo;
import modelo.dao.VeiculoDAO;

/**
 *
 * @author Evelyn
 */
@WebServlet(name = "VeiculoService", urlPatterns = {"/VeiculoServlet"})
public class VeiculoService extends HttpServlet {
    protected void processRequest(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String acao = request.getParameter("acao");

        VeiculoDAO vdao = new VeiculoDAO();
        Veiculo v = new Veiculo();

        try {

            if ("cadastrar".equals(acao)) {

                String placa = request.getParameter("placa");
                String tipo = request.getParameter("tipo");
                int idCliente = Integer.parseInt(
                        request.getParameter("idCliente"));

                Cliente cliente = new Cliente();
                cliente.setId(idCliente);

                v.setPlaca(placa.trim().toUpperCase());
                v.setTipo(TipoVeiculo.valueOf(tipo));
                v.setCliente(cliente);

                vdao.cadastrar(v);

                request.setAttribute("message",
                        "Veículo cadastrado com sucesso!");

                request.getRequestDispatcher("/jsp/resultado.jsp")
                        .forward(request, response);

                return;

            } else if ("listarPorCliente".equals(acao)) {

                int idCliente = Integer.parseInt(
                        request.getParameter("idCliente"));

                List<Veiculo> retorno = vdao.listarPorCliente(idCliente);

                request.setAttribute("retorno", retorno);

                request.getRequestDispatcher("/jsp/veiculos.jsp")
                        .forward(request, response);

                return;
            }

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

        } catch (ClassNotFoundException | SQLException |
                 IllegalArgumentException ex) {

            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            ex.printStackTrace();

            request.setAttribute("message",
                    "Erro ao realizar operação com veículo!");

            request.getRequestDispatcher("/jsp/erro.jsp")
                    .forward(request, response);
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
