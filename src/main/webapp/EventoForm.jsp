<%--
  Created by IntelliJ IDEA.
  User: Usuario
  Date: 06/11/2025
  Time: 11:25
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Nuevo evento</title>
</head>
<body>
<div class='container'>
    <h1 class='mb-3'>Crear evento</h1>
    <form method="POST" action="<%=request.getContextPath()%>/EventosServlet">
        <% if (request.getAttribute("error") != null) { %>
        <p style="color:red;"><%= request.getAttribute("error") %></p>
        <% } %>

        <div>
            <label>Título</label>
            <input type="text" name="titulo" required
                   value="<%= request.getAttribute("titulo")!=null ? request.getAttribute("titulo") : "" %>">
        </div>
        <div>
            <label>Descripción</label>
            <input type="text" name="descripcion"
                   value="<%= request.getAttribute("descripcion")!=null ? request.getAttribute("descripcion") : "" %>">
        </div>
        <div>
            <label>Fecha</label>
            <input type="date" name="fecha" required>
        </div>
        <div>
            <label>Lugar</label>
            <input type="text" name="lugar" required
                   value="<%= request.getAttribute("lugar")!=null ? request.getAttribute("lugar") : "" %>">
        </div>

        <button type="submit" class="btn btn-primary">Crear</button>
        <a href="<%=request.getContextPath()%>/EventosServlet?action=listar">Cancelar</a>
    </form>
</div>
</body>
</html>
