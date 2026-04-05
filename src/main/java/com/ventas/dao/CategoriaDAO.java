package com.ventas.dao;

import com.ventas.config.Conexion;
import com.ventas.model.Categoria;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {
	public int insertar(Categoria c) {
        String sql = "INSERT INTO categorias (nombre) VALUES (?)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public List<Categoria> listar() {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM categorias";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Categoria(rs.getInt(1), rs.getString(2)));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }
    
    public Categoria buscarPorId(int id) {
        String sql = "SELECT * FROM categorias WHERE id_categoria = ?";
        Categoria c = new Categoria();
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    c.setId(rs.getInt(1));
                    c.setNombre(rs.getString(2));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return c;
    }

    public int eliminar(int id) {
        String sql = "DELETE FROM categorias WHERE id_categoria = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) { return 0; }
    }

    public int actualizar(Categoria c) {
        String sql = "UPDATE categorias SET nombre = ? WHERE id_categoria = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setInt(2, c.getId());
            return ps.executeUpdate();
        } catch (SQLException e) { return 0; }
    }
}
