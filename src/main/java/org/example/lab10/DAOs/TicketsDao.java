package org.example.lab10.DAOs;

import org.example.lab10.DTOs.TicketsDTO;

import java.sql.*;
import java.util.ArrayList;

public class TicketsDao extends BaseDao{
    public ArrayList<TicketsDTO> listarTickets(){
        ArrayList<TicketsDTO> tickets = new ArrayList<>();
        String sql = "SELECT t.id_ticket_tipo, e.titulo, e.descripcion, e.fecha, e.lugar, t.nombre, t.precio, t.cupo_disponible " +
                "FROM evento e " +
                "INNER JOIN ticket_tipo t ON e.id_evento = t.id_evento;";
        try (Connection conn = this.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)){
             while(rs.next()){
                 TicketsDTO ticket = new TicketsDTO();
                 ticket.setId_ticket_tipo(rs.getInt("id_ticket_tipo"));
                 ticket.setTitulo(rs.getString("titulo"));
                 ticket.setDescripcion(rs.getString("descripcion"));
                 ticket.setFecha(rs.getTimestamp("fecha").toLocalDateTime());
                 ticket.setNombre(rs.getString("nombre"));
                 ticket.setLugar(rs.getString("lugar"));
                 ticket.setPrecio(rs.getDouble("precio"));
                 ticket.setCupoDisponible(rs.getInt("cupo_disponible"));
                 tickets.add(ticket);
             }
        } catch (SQLException ex){
            ex.printStackTrace();
        }

        return tickets;
    }

    public void crearTipoTicket(int idEvento, String nombre, double precio, int cupoTotal, int cupoDisponible){
        String sql = "INSERT INTO ticket_tipo (id_evento, nombre, precio, cupo_total, cupo_disponible) VALUES (?, ?, ?, ?, ?)";
        try(Connection conn = this.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setInt(1, idEvento);
            pstmt.setString(2, nombre);
            pstmt.setDouble(3, precio);
            pstmt.setInt(4, cupoTotal);
            pstmt.setInt(5, cupoDisponible);
            pstmt.executeUpdate();
        }catch(SQLException ex){
            ex.printStackTrace();
        }
    }

    public int eliminarTipoTicket(int idTicketTipo) {
        String sql = "DELETE FROM ticket_tipo WHERE id_ticket_tipo = ?";
        try (Connection conn = this.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idTicketTipo);
            return ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
            return 0;
        }
    }

}
