<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.Cliente"%>

<option value="">Selecione um cliente</option>

<%
    List<Cliente> lcli =
        (List<Cliente>) request.getAttribute("lcli");

    if (lcli != null) {
        for (Cliente c : lcli) {
%>

<option value="<%= c.getId() %>">
    <%= escapar(c.getNome()) %>
</option>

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