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
import model.TipoServico;
import modelo.dao.TipoServicoDAO;

/**
 *
 * @author Evelyn
 */
@WebServlet(name = "TipoServicoService", urlPatterns = {"/TipoServicoServlet"})
public class TipoServicoService extends HttpServlet {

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

            TipoServicoDAO tsdao = new TipoServicoDAO();
            TipoServico ts = new TipoServico();

            try {

                if ("cadastrar".equals(acao)) {

                    String nome = request.getParameter("nome");
                    if (tsdao.nomeExiste(nome)) {

                        request.setAttribute("message", "Serviço já cadastrado!");

                        response.setStatus(HttpServletResponse.SC_CONFLICT);

                        request.getRequestDispatcher("/jsp/erro.jsp")
                               .forward(request, response);

                        return;
                    }
                    String descricao = request.getParameter("descricao");
                    double preco = Double.parseDouble(request.getParameter("preco"));

                    ts.setNome(nome);
                    ts.setDescricao(descricao);
                    ts.setPreco(preco);

                    tsdao.cadastrar(ts);

                    request.setAttribute("message", "Serviço cadastrado com sucesso!");

                    request.getRequestDispatcher("/jsp/resultado.jsp").forward(request, response);

                    return;
                }

                List<TipoServico> lser = tsdao.listarTodos();

                request.setAttribute("lser", lser);

                request.getRequestDispatcher("/jsp/servicos.jsp").forward(request, response);

            } catch (ClassNotFoundException | SQLException | NumberFormatException ex) {

                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

                ex.printStackTrace();

                request.setAttribute("message", "Erro ao realizar operação com serviço!");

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