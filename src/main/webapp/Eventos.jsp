<%--
  Created by IntelliJ IDEA.
  User: Usuario
  Date: 06/11/2025
  Time: 11:24
  To change this template use File | Settings | File Templates.
--%>
<%@ page import="org.example.lab10.DTOs.EventosDTO" %>
<%@ page import="java.util.ArrayList" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    ArrayList<EventosDTO> eventos = (ArrayList<EventosDTO>) request.getAttribute("eventos");
%>
<html>
<head>
    <title>Lista de eventos</title>
</head>

<body>
<div style="background-color:#f2f2f2; padding:10px;">
    <a href="<%=request.getContextPath()%>/TicketsServlet?action=listar"
       style="margin-right:20px; text-decoration:none; color:black; font-weight:bold;">
        Tickets
    </a>
    <a href="<%=request.getContextPath()%>/ReservasServlet?action=listar"
       style="margin-right:20px; text-decoration:none; color:black; font-weight:bold;">
        Reservas
    </a>
    <a href="<%=request.getContextPath()%>/EventosServlet?action=listar"
       style="text-decoration:none; color:black; font-weight:bold;">
        Eventos
    </a>
</div>
<hr/>

<h2>Listado de eventos</h2>
<a href="<%=request.getContextPath()%>/EventosServlet?action=nuevo">
    <button type="button">Añadir evento</button>
</a>
<br/><br/>
<table border="1" cellpadding="6" cellspacing="0">
    <thead>
    <tr>
        <th>Título</th>
        <th>Descripción</th>
        <th>Fecha</th>
        <th>Lugar</th>
        <th>Acciones</th>
    </tr>
    </thead>
    <tbody>
    <%
        for (EventosDTO e : eventos) {
    %>
    <tr>
        <th><%= e.getTitulo() %></th>
        <th><%= e.getDescripcion() %></th>
        <th><%= e.getFecha() %></th>
        <th><%= e.getLugar() %></th>
        <th>
            <a href="<%=request.getContextPath()%>/EventosServlet?action=borrar&id=<%= e.getId_evento() %>">Borrar</a>
        </th>
    </tr>
    <%
        }
    %>
    </tbody>
</table>
</body>
</html>
