package org.example.lab10.Servets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.lab10.Beans.Eventos;
import org.example.lab10.DAOs.EventosDao;
import org.example.lab10.DAOs.TicketsDao;
import org.example.lab10.DTOs.TicketsDTO;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet(name = "TicketsServlet", urlPatterns = {"/TicketsServlet"})
public class TicketsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action")==null?"listar":request.getParameter("action");
        RequestDispatcher view;
        switch(action){
            case "listar":
                TicketsDao ticketsDao = new TicketsDao();
                ArrayList<TicketsDTO> tickets = ticketsDao.listarTickets();
                request.setAttribute("tickets", tickets);
                view = request.getRequestDispatcher("/Tickets.jsp");
                view.forward(request, response);
                break;
            case "borrar":
                int id = Integer.parseInt(request.getParameter("id"));
                TicketsDao ticketsdao = new TicketsDao();
                int rows = ticketsdao.eliminarTipoTicket(id);
                response.sendRedirect(request.getContextPath() + "/TicketsServlet?action=listar");
                break;
            case "nuevo":
                EventosDao eventosDao = new EventosDao();
                ArrayList<Eventos> eventos = eventosDao.listarEventos();
                request.setAttribute("eventos", eventos);

                view = request.getRequestDispatcher("/TicketForm.jsp");
                view.forward(request, response);
                break;

        }
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id_evento = Integer.parseInt(request.getParameter("idEvento"));
        String nombre = request.getParameter("nombre");
        double precio = Double.parseDouble(request.getParameter("precio"));
        int cupo_total = Integer.parseInt(request.getParameter("cupoTotal"));
        int cupo_disponible = Integer.parseInt(request.getParameter("cupoDisponible"));


        if (precio < 0 || cupo_total < 0 || cupo_disponible < 0 || cupo_disponible > cupo_total) {
            request.setAttribute("error", "Valores inválidos: precio ≥ 0, cupo total ≥ 0, cupo disponible ≥ 0 y cupo disponible ≤ cupo total.");
            EventosDao eventosDao = new EventosDao();
            request.setAttribute("eventos", eventosDao.listarEventos());

            request.getRequestDispatcher("/TicketForm.jsp").forward(request, response);
            return;
        }
        TicketsDao ticketsDao = new TicketsDao();
        ticketsDao.crearTipoTicket(id_evento, nombre, precio, cupo_total, cupo_disponible);
        response.sendRedirect(request.getContextPath()+"/TicketsServlet?action=listar"  );
    }
}
