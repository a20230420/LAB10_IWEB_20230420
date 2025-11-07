<%@ page import="org.example.lab10.Beans.Usuario" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.security.spec.ECField" %>
<%@ page import="org.example.lab10.Beans.Eventos" %>
<%@ page import="org.example.lab10.DTOs.TicketsDTO" %><%--
  Created by IntelliJ IDEA.
  User: Usuario
  Date: 06/11/2025
  Time: 09:41
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    ArrayList<Usuario> usuarios = (ArrayList<Usuario>) request.getAttribute("usuarios");
    ArrayList<Eventos> eventos = (ArrayList<Eventos>) request.getAttribute("eventos");
    ArrayList<TicketsDTO> tickets = (ArrayList<TicketsDTO>) request.getAttribute("tickets");
%>

<html>
<head>
    <title>Nueva reserva</title>
</head>
<body>
<div class='container'>
    <h1 class='mb-3'>Crear reserva</h1>
    <form method="POST" action="<%=request.getContextPath()%>/ReservasServlet">
        <% if (request.getAttribute("error") != null) { %>
        <p style="color:red;"><%= request.getAttribute("error") %></p>
        <% } %>

        <div>
            <label>Usuario</label>
            <select name="idUsuario" required>
                <option value="">--Selecciona--</option>
                <%
                    for (Usuario u : usuarios) {
                %>
                <option value="<%=u.getId_usuario()%>"><%=u.getNombres()%> <%=u.getApellidos()%></option>
                <%
                    }
                %>
            </select>
        </div>

        <div>
            <label>Evento</label>
            <select name="idEvento" required>
                <option value="">--Selecciona--</option>
                <%
                    for (Eventos e : eventos) {
                %>
                <option value="<%=e.getId_evento()%>"><%=e.getTitulo()%></option>
                <%
                    }
                %>
            </select>
        </div>

        <div>
            <label>Tipo de ticket</label>
            <select name="idTicketTipo" required>
                <option value="">--Selecciona--</option>
                <%
                    for (TicketsDTO t : tickets) {
                %>
                <option value="<%=t.getId_ticket_tipo()%>"><%=t.getNombre()%></option>
                <%
                    }
                %>
            </select>
        </div>

        <div>
            <label>Cantidad</label>
            <input type="number" name="cantidad" required min="1">
        </div>

        <button type="submit" class="btn btn-primary">Crear</button>
        <a href="<%=request.getContextPath()%>/ReservasServlet?action=listar">Cancelar</a>
    </form>
</div>
</body>
</html>