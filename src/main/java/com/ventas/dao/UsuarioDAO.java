package com.ventas.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.ventas.config.Conexion;
import com.ventas.model.Categoria;
import com.ventas.model.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
	public Usuario validar(String correo, String pass) {
		Usuario u = new Usuario();
		String sql = "SELECT * FROM usuarios WHERE correo = ? AND password = ?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, correo);
			ps.setString(2, pass);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					u.setId(rs.getInt("id_usuario"));
					u.setNombre(rs.getString("nombre"));
					u.setCorreo(rs.getString("correo"));
					u.setRol(rs.getString("rol"));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return u;
	}

	public List<Usuario> listar() {
		List<Usuario> lista = new ArrayList<>();
		String sql = "SELECT * FROM usuarios";
		try (Connection con = Conexion.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				Usuario u = new Usuario();
				u.setId(rs.getInt(1));
				u.setNombre(rs.getString(2));
				u.setCorreo(rs.getString(3));
				u.setRol(rs.getString(5));
				lista.add(u);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lista;
	}

	public int insertar(Usuario u) {
		String sql = "INSERT INTO usuarios (nombre, correo, password, rol) VALUES (?, ?, ?, ?)";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, u.getNombre());
			ps.setString(2, u.getCorreo());
			ps.setString(3, u.getPassword());
			ps.setString(4, u.getRol());
			return ps.executeUpdate();
		} catch (SQLException e) {
			return 0;
		}
	}

	public int eliminar(int id) {
		String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
		try (Connection con = Conexion.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			return ps.executeUpdate();
		} catch (SQLException e) {
			return 0;
		}
	}

	public Usuario buscarPorId(int id) {
        String sql = "SELECT * FROM usuarios WHERE id_usuario = ?";
        Usuario u = new Usuario();
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    u.setId(rs.getInt(1));
                    u.setNombre(rs.getString(2));
                    u.setCorreo(rs.getString(3));
                    u.setPassword(rs.getString(4));
                    u.setRol(rs.getString(5));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return u;
    }
	
	public int actualizar(Usuario u) {
        String sql = "UPDATE usuarios SET nombre = ?, correo = ?, correo = ?, password = ?, rol = ? WHERE id_usuario = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setString(3, u.getPassword());
            ps.setString(4, u.getRol());
            ps.setInt(5, u.getId());
            return ps.executeUpdate();
        } catch (SQLException e) { return 0; }
    }
	
}
