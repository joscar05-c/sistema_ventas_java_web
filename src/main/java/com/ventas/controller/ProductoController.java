package com.ventas.controller;

import com.ventas.dao.ProductoDAO;
import com.ventas.model.Producto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

// Esta anotación define la URL con la que accederemos al servlet desde el navegador
@WebServlet(name = "ProductoController", urlPatterns = { "/Productos" })
public class ProductoController extends HttpServlet {

	private ProductoDAO pdao = new ProductoDAO();

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String acc = request.getParameter("accion");
		if ("eliminar".equals(acc)) {
			pdao.eliminar(Integer.parseInt(request.getParameter("id")));
		}
		response.sendRedirect("AdminPanel?menu=productos");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String acc = request.getParameter("accion");

		Producto p = new Producto();
		p.setNombre(request.getParameter("txtNombre"));
		p.setPrecio(Double.parseDouble(request.getParameter("txtPrecio")));
		p.setStock(Integer.parseInt(request.getParameter("txtStock")));
		p.setIdCategoria(Integer.parseInt(request.getParameter("txtIdCat")));

		if ("insertar".equals(acc)) {
			pdao.insertar(p);
		} else if ("actualizar".equals(acc)) {
			p.setId(Integer.parseInt(request.getParameter("txtId")));
			pdao.actualizar(p);
		}
		response.sendRedirect("AdminPanel?menu=productos");
	}

	private void listarProductos(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// 1. Obtenemos los datos desde el DAO
		List<Producto> lista = pdao.listar();

		// 2. Guardamos la lista en el "alcance de la petición" (request scope)
		// Esto permite que el JSP pueda ver la variable 'misProductos'
		request.setAttribute("misProductos", lista);

		// 3. Despachamos (enviamos) la petición al archivo JSP de la vista
		request.getRequestDispatcher("vistas/productos/listar-productos.jsp").forward(request, response);
	}
}