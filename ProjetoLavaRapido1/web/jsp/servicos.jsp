<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.TipoServico"%>

<option value="">Selecione um serviço</option>

<%
    List<TipoServico> lser =
        (List<TipoServico>) request.getAttribute("lser");

    if (lser != null) {
        for (TipoServico ts : lser) {
%>

<option value="<%= escapar(ts.getNome()) %>">
    <%= escapar(ts.getNome()) %>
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