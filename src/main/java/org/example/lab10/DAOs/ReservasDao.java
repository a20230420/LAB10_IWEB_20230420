package org.example.lab10.DAOs;

import org.example.lab10.Beans.Eventos;
import org.example.lab10.DTOs.ReservasDTO;
import org.example.lab10.DTOs.TicketsDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ReservasDao extends BaseDao{

    public ArrayList<ReservasDTO> listarReservas() {
        ArrayList<ReservasDTO> list = new ArrayList<>();
        String sql = "SELECT ri.id_item, e.titulo, e.fecha, u.nombres, u.apellidos, u.email, " +
                "tt.nombre AS nombre_ticket, ri.cantidad " +
                "FROM reserva_item ri " +
                "JOIN usuario u ON u.id_usuario = ri.id_usuario " +
                "JOIN ticket_tipo tt ON tt.id_ticket_tipo = ri.id_ticket_tipo " +
                "JOIN evento e ON e.id_evento = tt.id_evento";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ReservasDTO r = new ReservasDTO();
                r.setId_item(rs.getInt("id_item"));
                r.setTituloEvento(rs.getString("titulo"));
                r.setFechaEvento(rs.getTimestamp("fecha").toLocalDateTime());
                r.setUsuarioNombres(rs.getString("nombres"));
                r.setUsuarioApellidos(rs.getString("apellidos"));
                r.setUsuarioEmail(rs.getString("email"));
                r.setNombreTicket(rs.getString("nombre_ticket"));
                r.setCantidad(rs.getInt("cantidad"));
                list.add(r);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void crearReserva(int idUsuario, int idTicketTipo, int cantidad) {
        String sql = "INSERT INTO reserva_item (id_usuario, id_ticket_tipo, cantidad) VALUES (?, ?, ?)";
        try (Connection conn = this.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.setInt(2, idTicketTipo);
            ps.setInt(3, cantidad);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void cancelarReserva(int idItem) {
        String sql = "DELETE FROM reserva_item WHERE id_item = ?";
        try (Connection conn = this.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idItem);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
