<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    String mensagem = (String) request.getAttribute("message");

    if (mensagem == null) {
        mensagem = "Erro ao realizar a operação!";
    }
%>

<%= mensagem %>