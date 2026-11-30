/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import model.Cliente;
import modelo.dao.ClienteDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "ClienteService", urlPatterns = {"/ClienteServlet"})
public class ClienteService extends HttpServlet {

    protected void processRequest(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String acao = request.getParameter("acao");

        ClienteDAO cdao = new ClienteDAO();
        Cliente c = new Cliente();

        try { if ("cadastrar".equals(acao)) {

                String nome = request.getParameter("nome");
                String cpf = request.getParameter("cpf");
                if (cdao.cpfExiste(cpf, 0)) {

                    request.setAttribute("message", "CPF já cadastrado!");

                    response.setStatus(HttpServletResponse.SC_CONFLICT);

                    request.getRequestDispatcher("/jsp/erro.jsp")
                           .forward(request, response);

                    return;
                }

              
                String email = request.getParameter("email");
                String telefone = request.getParameter("telefone");

                c.setNome(nome);
                c.setCpf(cpf);
                c.setEmail(email);
                c.setTelefone(telefone);

                cdao.cadastrar(c);

                request.setAttribute("message", "Cliente cadastrado com sucesso!");
                request.getRequestDispatcher("/jsp/resultado.jsp").forward(request, response);
                return;

            } else if ("excluir".equals(acao)) {

                int id = Integer.parseInt(request.getParameter("id"));

                c.setId(id);

                cdao.deletar(c);

                request.setAttribute("message", "Cliente excluído com sucesso!");
                
                request.getRequestDispatcher("/jsp/resultado.jsp").forward(request, response);

                return;
            } else if ("consultarById".equals(acao)) {

                int id = Integer.parseInt(request.getParameter("id"));

                c.setId(id);

                c = cdao.consultarById(c);

                request.setAttribute("cliente", c);
                request.getRequestDispatcher("/jsp/consultarCliente.jsp").forward(request, response);

                return;
            } else if ("atualizar".equals(acao)) {

                int id = Integer.parseInt(request.getParameter("id"));
                String nome = request.getParameter("nome");
                String cpf = request.getParameter("cpf");
                if (cdao.cpfExiste(cpf, id)) {

                    request.setAttribute("message", "CPF já cadastrado em outro cliente!");

                    response.setStatus(HttpServletResponse.SC_CONFLICT);

                    request.getRequestDispatcher("/jsp/erro.jsp")
                           .forward(request, response);

                    return;
                }
                String email = request.getParameter("email");
                String telefone = request.getParameter("telefone");

                c.setId(id);
                c.setNome(nome);
                c.setCpf(cpf);
                c.setEmail(email);
                c.setTelefone(telefone);

                cdao.atualizar(c);

                request.setAttribute("message", "Cliente atualizado com sucesso!");
                
                request.getRequestDispatcher("/jsp/resultado.jsp").forward(request, response);

                return;

            }else if ("listarSelect".equals(acao)) {

            List<Cliente> lcli = cdao.listarTodos();

            request.setAttribute("lcli", lcli);

            request.getRequestDispatcher("/jsp/clientesSelect.jsp")
                    .forward(request, response);

            return;
        }

                    List<Cliente> lcli = cdao.listarTodos();

                    request.setAttribute("lcli", lcli);

                    request.getRequestDispatcher("/jsp/clientes.jsp").forward(request, response);

                } catch (ClassNotFoundException | SQLException | NumberFormatException ex) {

                    System.out.println("Erro: " + ex.getMessage());
                    response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                    request.setAttribute("message", ex.getMessage());

                    ex.printStackTrace();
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
    protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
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
