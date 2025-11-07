package org.example.lab10.Servets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.lab10.DAOs.EventosDao;
import org.example.lab10.DAOs.ReservasDao;
import org.example.lab10.DAOs.TicketsDao;
import org.example.lab10.DAOs.UsuariosDao;
import org.example.lab10.DTOs.ReservasDTO;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet(name="ReservasServlet", urlPatterns={"/ReservasServlet"})
public class ReservasServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action")==null ? "listar" : req.getParameter("action");
        RequestDispatcher view;
        switch (action) {
            case "listar":
                ArrayList<ReservasDTO> reservas = new ReservasDao().listarReservas();
                req.setAttribute("reservas", reservas);
                view = req.getRequestDispatcher("/Reservas.jsp");
                view.forward(req, resp);
                break;
            case "borrar":
                int id = Integer.parseInt(req.getParameter("id"));
                new ReservasDao().cancelarReserva(id);
                resp.sendRedirect(req.getContextPath()+"/ReservasServlet?action=listar");
                break;
            case "nuevo":
                req.setAttribute("usuarios", new UsuariosDao().listarUsuarios());
                req.setAttribute("eventos", new EventosDao().listarEventos());
                req.setAttribute("tickets", new TicketsDao().listarTickets());
                view = req.getRequestDispatcher("/ReservaForm.jsp");
                view.forward(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int idUsuario = Integer.parseInt(req.getParameter("idUsuario"));
        int idTicket  = Integer.parseInt(req.getParameter("idTicketTipo"));
        int cantidad  = Integer.parseInt(req.getParameter("cantidad"));

        if (cantidad <= 0) {
            req.setAttribute("error", "Cantidad inválida: debe ser mayor que 0.");
            req.setAttribute("usuarios", new UsuariosDao().listarUsuarios());
            req.setAttribute("eventos", new EventosDao().listarEventos());
            req.setAttribute("tickets", new TicketsDao().listarTickets());
            req.getRequestDispatcher("/ReservaForm.jsp").forward(req, resp);
            return;
        }
        ReservasDao reservasDao = new ReservasDao();
        reservasDao.crearReserva(idUsuario, idTicket, cantidad);
        resp.sendRedirect(req.getContextPath()+"/ReservasServlet?action=listar");
    }
}
