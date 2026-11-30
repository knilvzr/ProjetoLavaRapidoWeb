<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.Veiculo"%>

<option value="">Selecione um veículo</option>

<%
    List<Veiculo> retorno =
        (List<Veiculo>) request.getAttribute("retorno");

    if (retorno != null) {
        for (Veiculo v : retorno) {
%>

<option value="<%= escapar(v.getPlaca()) %>">
    <%= escapar(v.getPlaca()) %>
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
