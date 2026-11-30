<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Cliente"%>

<%
    Cliente c = (Cliente) request.getAttribute("cliente");

    if (c != null && c.getId() > 0) {
%>

<div id="clienteConsultado">

    <span id="retornoId"><%= c.getId() %></span>

    <span id="retornoNome"><%= escapar(c.getNome()) %></span>

    <span id="retornoCpf"><%= escapar(c.getCpf()) %></span>

    <span id="retornoEmail"><%= escapar(c.getEmail()) %></span>

    <span id="retornoTelefone"><%= escapar(c.getTelefone()) %></span>

</div>

<%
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