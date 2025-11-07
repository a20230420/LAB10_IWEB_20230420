<%@ page import="org.example.lab10.DTOs.ReservasDTO" %>
<%@ page import="java.util.ArrayList" %><%--
  Created by IntelliJ IDEA.
  User: Usuario
  Date: 06/11/2025
  Time: 09:41
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    ArrayList<ReservasDTO> reservas = (ArrayList<ReservasDTO>) request.getAttribute("reservas");
%>
<html>
<head>
    <title>Lista de reservas</title>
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

<h2>Listado de reservas</h2>
<a href="<%=request.getContextPath()%>/ReservasServlet?action=nuevo">
    <button type="button">Añadir reserva</button>
</a>
<br/><br/>
<table border="1" cellpadding="6" cellspacing="0">
    <thead>
    <tr>
        <th>Evento</th>
        <th>Fecha del evento</th>
        <th>Usuario</th>
        <th>Email</th>
        <th>Ticket</th>
        <th>Cantidad</th>
        <th>Acciones</th>
    </tr>
    </thead>
    <%
        for(ReservasDTO r : reservas){
    %>
    <tbody>
    <tr>
        <th><%=r.getTituloEvento()%></th>
        <th><%=r.getFechaEvento()%></th>
        <th><%=r.getUsuarioNombres()%> <%=r.getUsuarioApellidos()%></th>
        <th><%=r.getUsuarioEmail()%></th>
        <th><%=r.getNombreTicket()%></th>
        <th><%=r.getCantidad()%></th>
        <th>
            <a href="<%=request.getContextPath()%>/ReservasServlet?action=borrar&id=<%=r.getId_item()%>">
                Cancelar
            </a>
        </th>
    </tr>
    <%
        }
    %>
    </tbody>
</table>
</body>
</html>
