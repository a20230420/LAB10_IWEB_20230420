package org.example.lab10.DAOs;

import org.example.lab10.Beans.Eventos;
import org.example.lab10.DTOs.EventosDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class EventosDao extends BaseDao{
    public ArrayList<Eventos> listarEventos(){
        ArrayList<Eventos> eventos = new ArrayList<>();
        String sql = "SELECT id_evento, titulo, descripcion, fecha, lugar FROM evento";
        try(Connection conn = this.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery()){
            while (rs.next()){
                Eventos e = new Eventos();
                e.setId_evento(rs.getInt("id_evento"));
                e.setTitulo(rs.getString("titulo"));
                e.setDescripcion(rs.getString("descripcion"));
                e.setFecha(rs.getTimestamp("fecha").toLocalDateTime());
                e.setLugar(rs.getString("lugar"));
                eventos.add(e);
            }
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        return eventos;
    }

    // LISTAR para la tabla
    public ArrayList<EventosDTO> listarEventosDTO() {
        ArrayList<EventosDTO> list = new ArrayList<>();
        String sql = "SELECT id_evento, titulo, descripcion, fecha, lugar FROM evento";
        try (Connection conn = this.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                EventosDTO e = new EventosDTO();
                e.setId_evento(rs.getInt("id_evento"));
                e.setTitulo(rs.getString("titulo"));
                e.setDescripcion(rs.getString("descripcion"));
                e.setFecha(rs.getTimestamp("fecha").toLocalDateTime());
                e.setLugar(rs.getString("lugar"));
                list.add(e);
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return list;
    }

    public void crearEvento(String titulo, String descripcion, LocalDateTime fecha, String lugar) {
        String sql = "INSERT INTO evento (titulo, descripcion, fecha, lugar) VALUES (?, ?, ?, ?)";
        try (Connection conn = this.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, titulo);
            ps.setString(2, descripcion);
            ps.setTimestamp(3, java.sql.Timestamp.valueOf(fecha));
            ps.setString(4, lugar);
            ps.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void eliminarEvento(int idEvento) {
        String sql = "DELETE FROM evento WHERE id_evento = ?";
        try (Connection conn = this.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEvento);
            ps.executeUpdate();
        } catch (SQLException ex) { ex.printStackTrace(); }
    }
}
