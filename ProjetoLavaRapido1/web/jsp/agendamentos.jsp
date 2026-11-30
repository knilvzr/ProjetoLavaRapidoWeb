<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.Agendamento"%>
<%@page import="java.time.format.DateTimeFormatter"%>

<%
    List<Agendamento> retorno =
        (List<Agendamento>) request.getAttribute("retorno");

    DateTimeFormatter formato =
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    if (retorno != null) {

        for (Agendamento a : retorno) {
%>

<tr onclick="selecionarAgendamento(<%= a.getId() %>)">

    <td><%= a.getId() %></td>

    <td><%= a.getDataHora().format(formato) %></td>

    <td><%= escapar(a.getCliente().getNome()) %></td>

    <td><%= escapar(a.getTipoServico().getNome()) %></td>

    <td><%= a.getStatus().name() %></td>

    <td><%= escapar(a.getVeiculo().getPlaca()) %></td>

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
