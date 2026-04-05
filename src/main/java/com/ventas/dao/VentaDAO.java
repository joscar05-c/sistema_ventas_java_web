package com.ventas.dao;

import com.ventas.config.Conexion;
import com.ventas.model.Venta;
import com.ventas.model.DetalleVenta;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class VentaDAO {

	public int registrarVenta(Venta v) {
		String sqlVenta = "INSERT INTO ventas (total, id_usuario) VALUES (?, ?)";
		String sqlDetalle = "INSERT INTO detalle_ventas (id_venta, id_producto, cantidad, precio_unitario) VALUES (?, ?, ?, ?)";

		int idGenerado = 0;

		try (Connection con = Conexion.getConnection()) {
			con.setAutoCommit(false); // Inicia la transacción

			try (PreparedStatement psV = con.prepareStatement(sqlVenta, Statement.RETURN_GENERATED_KEYS)) {
				psV.setDouble(1, v.getTotal());
				psV.setInt(2, v.getIdUsuario());
				psV.executeUpdate();

				ResultSet rs = psV.getGeneratedKeys();
				if (rs.next()) {
					idGenerado = rs.getInt(1);
				}

				try (PreparedStatement psD = con.prepareStatement(sqlDetalle)) {
					for (DetalleVenta d : v.getDetalles()) {
						psD.setInt(1, idGenerado);
						psD.setInt(2, d.getIdProducto());
						psD.setInt(3, d.getCantidad());
						psD.setDouble(4, d.getPrecioUnitario());
						psD.executeUpdate();

						String sqlStock = "UPDATE productos SET stock = stock - ? WHERE id_producto = ?";
						try (PreparedStatement psStock = con.prepareStatement(sqlStock)) {
							psStock.setInt(1, d.getCantidad());
							psStock.setInt(2, d.getIdProducto());
							psStock.executeUpdate();
						}
					}
				}
				con.commit(); // Todo bien, guardamos cambios
			} catch (SQLException e) {
				con.rollback(); // Algo falló, deshacemos todo
				e.printStackTrace();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return idGenerado;
	}

	public List<Venta> listarVentas() {
		List<Venta> lista = new ArrayList<>();
		// Join para traer el nombre del usuario que vendió
		String sql = "SELECT v.*, u.nombre AS nombre_vendedor FROM ventas v INNER JOIN usuarios u ON v.id_usuario = u.id_usuario ORDER BY v.fecha DESC";

		try (Connection con = Conexion.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				Venta v = new Venta();
				v.setId(rs.getInt("id_venta"));
				v.setFecha(rs.getString("fecha"));
				v.setTotal(rs.getDouble("total"));
				v.setNombreUsuario(rs.getString("nombre_vendedor"));
				lista.add(v);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lista;
	}
	
	public List<DetalleVenta> listarDetallesPorVenta(int idVenta) {
	    List<DetalleVenta> lista = new ArrayList<>();
	    String sql = "SELECT d.*, p.nombre FROM detalle_ventas d " +
	                 "INNER JOIN productos p ON d.id_producto = p.id_producto " +
	                 "WHERE d.id_venta = ?";
	    try (Connection con = Conexion.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setInt(1, idVenta);
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                DetalleVenta d = new DetalleVenta();
	                d.setIdProducto(rs.getInt("id_producto"));
	                d.setNombreProducto(rs.getString("nombre"));
	                d.setCantidad(rs.getInt("cantidad"));
	                d.setPrecioUnitario(rs.getDouble("precio_unitario"));
	                lista.add(d);
	            }
	        }
	    } catch (SQLException e) { e.printStackTrace(); }
	    return lista;
	}
}