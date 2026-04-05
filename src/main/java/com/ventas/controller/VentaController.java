package com.ventas.controller;

import com.ventas.dao.ProductoDAO;
import com.ventas.dao.VentaDAO;
import com.ventas.model.DetalleVenta;
import com.ventas.model.Producto;
import com.ventas.model.Venta;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "VentaController", urlPatterns = { "/VentaController" })
public class VentaController extends HttpServlet {

	private ProductoDAO pdao = new ProductoDAO();
	private VentaDAO vdao = new VentaDAO();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String accion = request.getParameter("accion");
		String origen = request.getParameter("origen");
		HttpSession session = request.getSession();

		// Inicializar el carrito si no existe
		List<DetalleVenta> carrito = (List<DetalleVenta>) session.getAttribute("carrito");
		if (carrito == null) {
			carrito = new ArrayList<>();
			session.setAttribute("carrito", carrito);
		}

		// --- EL ESCUDO PROTECTOR ---
		if ("agregar".equals(accion)) {
			String strIdp = request.getParameter("idp");
			String strCant = request.getParameter("txtCantidad");

			// Verificamos que ninguno sea null o esté vacío antes de procesar
			if (strIdp != null && !strIdp.isEmpty() && strCant != null && !strCant.isEmpty()) {
				try {
					int idp = Integer.parseInt(strIdp);
					int cant = Integer.parseInt(strCant);

					Producto p = pdao.buscar(idp); // Usamos la variable pdao declarada arriba

					// Validamos si el producto existe
					if (p.getId() != 0) {
						int cantEnCarrito = 0;
						for (DetalleVenta dv : carrito) {
							if (dv.getIdProducto() == p.getId()) {
								cantEnCarrito = dv.getCantidad();
								break;
							}
						}

						// Validación de Stock
						if ((cantEnCarrito + cant) > p.getStock()) {
							response.sendRedirect("AdminPanel?menu=nueva_venta&error=stock&max=" + p.getStock());
							return;
						}

						// Lógica de agregar/actualizar
						boolean existe = false;
						for (DetalleVenta dv : carrito) {
							if (dv.getIdProducto() == p.getId()) {
								dv.setCantidad(dv.getCantidad() + cant);
								existe = true;
								break;
							}
						}

						if (!existe) {
							DetalleVenta item = new DetalleVenta();
							item.setIdProducto(p.getId());
							item.setNombreProducto(p.getNombre());
							item.setPrecioUnitario(p.getPrecio());
							item.setCantidad(cant);
							carrito.add(item);
						}
					}
				} catch (NumberFormatException e) {
					// Si alguien intenta meter texto donde van números
					System.out.println("Error de formato: " + e.getMessage());
				}
			}
			// --- AQUÍ VA EL REDIRECCIONAMIENTO INTELIGENTE ---
			if ("productos".equals(origen)) {
				// Si viene de la lista, lo devolvemos ahí con un mensaje de éxito
				response.sendRedirect("AdminPanel?menu=productos&msj=agregado");
			} else {
				// Si viene del POS o cualquier otro lado, se queda en Nueva Venta
				response.sendRedirect("AdminPanel?menu=nueva_venta");
			}
			return;
		}

		if ("limpiar".equals(accion)) {
			session.removeAttribute("carrito");
			response.sendRedirect("AdminPanel?menu=nueva_venta");
			return;
		}

		if ("quitar".equals(accion)) {
			int indice = Integer.parseInt(request.getParameter("indice"));
			if (carrito != null && indice < carrito.size()) {
				carrito.remove(indice);
			}
			response.sendRedirect("AdminPanel?menu=nueva_venta");
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String accion = request.getParameter("accion");
		HttpSession session = request.getSession();
		List<DetalleVenta> carrito = (List<DetalleVenta>) session.getAttribute("carrito");

		if ("finalizar_venta".equals(accion) && carrito != null && !carrito.isEmpty()) {
			Venta v = new Venta();
			v.setTotal(Double.parseDouble(request.getParameter("totalVenta")));
			v.setIdUsuario(1); // O el ID del usuario logueado
			v.setDetalles(carrito);

			VentaDAO vdao = new VentaDAO();
			int res = vdao.registrarVenta(v);

			if (res > 0) {
				session.removeAttribute("carrito"); // Limpiamos el carrito
				response.sendRedirect("AdminPanel?menu=ventas&msj=exito");
			} else {
				response.sendRedirect("AdminPanel?menu=nueva_venta&msj=error");
			}
		}
	}
}