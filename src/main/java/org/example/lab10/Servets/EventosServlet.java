package org.example.lab10.Servets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.lab10.DAOs.EventosDao;
import org.example.lab10.DTOs.EventosDTO;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

@WebServlet(name = "EventosServlet", urlPatterns = {"/EventosServlet"})
public class EventosServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action") == null ? "listar" : request.getParameter("action");
        RequestDispatcher view;
        switch (action) {
            case "listar":
                ArrayList<EventosDTO> eventos = new EventosDao().listarEventosDTO();
                request.setAttribute("eventos", eventos);
                view = request.getRequestDispatcher("/Eventos.jsp");
                view.forward(request, response);
                break;

            case "nuevo":
                view = request.getRequestDispatcher("/EventoForm.jsp");
                view.forward(request, response);
                break;

            case "borrar":
                int id = Integer.parseInt(request.getParameter("id"));
                new EventosDao().eliminarEvento(id);
                response.sendRedirect(request.getContextPath() + "/EventosServlet?action=listar");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String titulo = request.getParameter("titulo");
        String descripcion = request.getParameter("descripcion");
        String fechaStr = request.getParameter("fecha");
        String lugar = request.getParameter("lugar");

        LocalDateTime hoy = LocalDateTime.now();
        LocalDateTime fecha = null;
        try {
            fecha = LocalDate.parse(fechaStr).atStartOfDay();
        } catch (Exception ignored) {}

        if (fecha == null || fecha.isBefore(hoy)) {
            request.setAttribute("error", "Fecha inválida: la fecha del evento debe ser hoy o mayor.");
            request.setAttribute("titulo", titulo);
            request.setAttribute("descripcion", descripcion);
            request.setAttribute("lugar", lugar);
            request.getRequestDispatcher("/EventoForm.jsp").forward(request, response);
            return;
        }

        new EventosDao().crearEvento(titulo, descripcion, fecha, lugar);
        response.sendRedirect(request.getContextPath() + "/EventosServlet?action=listar");


    }
}
