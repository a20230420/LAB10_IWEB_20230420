<%@ page import="org.example.lab10.DTOs.TicketsDTO" %>
<%@ page import="java.util.ArrayList" %><%--
  Created by IntelliJ IDEA.
  User: Usuario
  Date: 06/11/2025
  Time: 06:00
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    ArrayList<TicketsDTO> tickets = (ArrayList<TicketsDTO>) request.getAttribute("tickets");
%>
<html>
<head>
    <title>Lista de tickets</title>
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

<h2>Listado de tickets</h2>
<a href="<%=request.getContextPath()%>/TicketsServlet?action=nuevo">
    <button type="button">Crear tipo de ticket</button>
</a>
<br/><br/>
<table border="1" cellpadding="6" cellspacing="0">
    <thead>
    <tr>
        <th>Evento</th>
        <th>Descripcion</th>
        <th>Fecha</th>
        <th>Lugar</th>
        <th>Nombre</th>
        <th>Precio</th>
        <th>Cupo Disponible</th>
        <th>Acciones</th>
    </tr>
    </thead>
    <%
        for(TicketsDTO t : tickets){
    %>
    <tbody>
    <tr>
        <th><%=t.getTitulo()%></th>
        <th><%=t.getDescripcion()%></th>
        <th><%=t.getFecha()%></th>
        <th><%=t.getLugar()%></th>
        <th><%=t.getNombre()%></th>
        <th><%=t.getPrecio()%></th>
        <th><%=t.getCupoDisponible()%></th>
        <th>
            <a href="<%=request.getContextPath()%>/TicketsServlet?action=borrar&id=<%=t.getId_ticket_tipo()%>">
                Borrar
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
