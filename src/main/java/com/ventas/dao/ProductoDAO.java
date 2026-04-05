package com.ventas.dao;

import com.ventas.config.Conexion;
import com.ventas.model.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {
	public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos";
        
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Producto p = new Producto();
                p.setId(rs.getInt("id_producto"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio_venta"));
                p.setStock(rs.getInt("stock"));
                lista.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
	public Producto buscar(int id) {
	    String sql = "SELECT * FROM productos WHERE id_producto = ?";
	    Producto p = new Producto();
	    
	    try (Connection con = Conexion.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        
	        ps.setInt(1, id);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                p.setId(rs.getInt("id_producto"));
	                p.setNombre(rs.getString("nombre"));
	                p.setPrecio(rs.getDouble("precio_venta"));
	                p.setStock(rs.getInt("stock"));
	                p.setIdCategoria(rs.getInt("id_categoria"));
	            }
	        }
	    } catch (SQLException e) {
	        System.err.println("Error al buscar producto: " + e.getMessage());
	    }
	    return p;
	}
	public int insertar(Producto p) {
	    String sql = "INSERT INTO productos (nombre, precio_venta, stock, id_categoria) VALUES (?, ?, ?, ?)";
	    try (Connection con = Conexion.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, p.getNombre());
	        ps.setDouble(2, p.getPrecio());
	        ps.setInt(3, p.getStock());
	        ps.setInt(4, p.getIdCategoria());
	        return ps.executeUpdate();
	    } catch (SQLException e) { return 0; }
	}

	public int actualizar(Producto p) {
	    String sql = "UPDATE productos SET nombre=?, precio_venta=?, stock=?, id_categoria=? WHERE id_producto=?";
	    try (Connection con = Conexion.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, p.getNombre());
	        ps.setDouble(2, p.getPrecio());
	        ps.setInt(3, p.getStock());
	        ps.setInt(4, p.getIdCategoria());
	        ps.setInt(5, p.getId());
	        return ps.executeUpdate();
	    } catch (SQLException e) { return 0; }
	}

	public int eliminar(int id) {
	    String sql = "DELETE FROM productos WHERE id_producto = ?";
	    try (Connection con = Conexion.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setInt(1, id);
	        return ps.executeUpdate();
	    } catch (SQLException e) { return 0; }
	}
}
