<%@ page import="java.util.ArrayList" %>
<%@ page import="org.example.lab10.Beans.Eventos" %><%--
  Created by IntelliJ IDEA.
  User: Usuario
  Date: 06/11/2025
  Time: 06:39
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    ArrayList<Eventos> eventos = (ArrayList<Eventos>) request.getAttribute("eventos");
%>


<html>
<head>
    <title>Nuevo tipo de ticket</title>
</head>
<body>
<div class = 'container'>
    <h1 class='mb-3'>Crear tipo de ticket</h1>
    <form method="POST" action="<%=request.getContextPath()%>/TicketsServlet">
        <% if (request.getAttribute("error") != null) { %>
        <p style="color:red;"><%= request.getAttribute("error") %></p>
        <% } %>
        <div>
            <label>Evento</label>
            <select name="idEvento" required>
                <option value="">--Selecciona--</option>
                <%
                    for(Eventos e : eventos){
                %>
                <option value="<%= e.getId_evento()%>"><%= e.getTitulo()%></option>
                <%
                    }
                %>
            </select>
        </div>
        <div>
            <label>Nombre</label>
            <input type="text" name="nombre" required>
        </div>
        <div>
            <label>Precio</label>
            <input type="number" name="precio" required min="0" step="0.01">
        </div>
        <div>
            <label>Cupo total</label>
            <input type="number" name="cupoTotal" required>
        </div>
        <div>
            <label>Cupo disponible</label>
            <input type="number" name="cupoDisponible" required>
        </div>

        <button type="submit" class="btn btn-primary">Crear</button>
        <a href="<%=request.getContextPath()%>/TicketsServlet?action=listar">Cancelar</a>
    </form>
</div>
</body>
</html>
