<%-- 
    Document   : index
    Created on : 29 de nov. de 2026, 12:40:23
    Author     : Evelyn
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.Cliente"%>

<%
    List<Cliente> lcli = (List<Cliente>) request.getAttribute("lcli");

    if (lcli != null) {
        for (Cliente c : lcli) {
%>

<tr onclick="selecionarCliente(<%= c.getId() %>)">

    <td><%= c.getId() %></td>
    <td><%= escapar(c.getNome()) %></td>
    <td><%= escapar(c.getCpf()) %></td>
    <td><%= escapar(c.getEmail()) %></td>
    <td><%= escapar(c.getTelefone()) %></td>

</tr>

<%
        }
    }
%>

<%!
    private String escapar(String valor) {
        if (valor == null) {
            return "";
        }

        return valor.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
%>
