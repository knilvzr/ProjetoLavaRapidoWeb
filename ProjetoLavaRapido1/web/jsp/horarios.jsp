<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="java.time.LocalTime"%>

<option value="">Selecione um horário</option>

<%
    List<LocalTime> disponiveis =
        (List<LocalTime>) request.getAttribute("disponiveis");

    if (disponiveis != null) {

        for (LocalTime horario : disponiveis) {
%>

    <option value="<%= horario.toString() %>">
        <%= horario.toString() %>
    </option>

<%
        }
    }
%>
