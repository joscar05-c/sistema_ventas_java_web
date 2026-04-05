package com.ventas.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

import com.ventas.dao.CategoriaDAO;
import com.ventas.dao.ProductoDAO;
import com.ventas.dao.UsuarioDAO;
import com.ventas.dao.VentaDAO;
import com.ventas.model.Categoria;
import com.ventas.model.Producto;
import com.ventas.model.Usuario;

@WebServlet(name = "AdminController", urlPatterns = { "/AdminPanel" })
public class AdminController extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// 1. Verificamos la sesión primero
		HttpSession session = request.getSession();

		if (session.getAttribute("usuarioLogueado") == null) {
			// Si no hay sesión, mandamos al Login y USAMOS RETURN para salir del método
			response.sendRedirect("Login");
			return;
		}

		// 2. Si el código llega aquí, es porque SÍ hay sesión.
		// Capturamos el menú
		String menu = request.getParameter("menu");
		if (menu == null)
			menu = "inicio";

		// 3. Procesamos la lógica de datos según el menú
		switch (menu) {
		case "usuarios":
			request.setAttribute("listaUsuarios", new UsuarioDAO().listar());
			break;
		case "nuevo_user":
			// Mostrar form
			break;
		case "editar_user":
			int idU = Integer.parseInt(request.getParameter("id"));
			Usuario userEdit = new UsuarioDAO().buscarPorId(idU);
			request.setAttribute("usuario", userEdit); // Cargamos el objeto para el formulario
			break;
		case "productos":
			request.setAttribute("misProductos", new ProductoDAO().listar());
			break;

		case "nuevo_prod":
			// Necesitamos las categorías para el select del formulario
			request.setAttribute("listaCategorias", new CategoriaDAO().listar());
			break;

		case "editar_prod":
			int idP = Integer.parseInt(request.getParameter("id"));
			request.setAttribute("producto", new ProductoDAO().buscar(idP));
			request.setAttribute("listaCategorias", new CategoriaDAO().listar());
			break;

		case "ventas":
			VentaDAO vdaoReporte = new VentaDAO();
			request.setAttribute("misVentas", vdaoReporte.listarVentas());
			break;
		case "nueva_cat":
			// Solo mostramos el formulario
			break;
		case "editar_cat":
			int idCat = Integer.parseInt(request.getParameter("id"));
			Categoria cat = new CategoriaDAO().buscarPorId(idCat);
			request.setAttribute("categoria", cat); // Pasamos la categoria actual al form
			break;
		case "categorias":
			request.setAttribute("listaCats", new CategoriaDAO().listar());
			break;

		case "vender":
			// 1. Capturamos el ID del producto que viene por la URL
			int idp = Integer.parseInt(request.getParameter("idp"));

			// 2. Buscamos el producto para tener su nombre, precio y stock
			ProductoDAO pdaoVenta = new ProductoDAO();
			Producto prod = pdaoVenta.buscar(idp);

			// 3. Lo enviamos a la vista
			request.setAttribute("prod", prod);
			break;
		case "nueva_venta":
			request.setAttribute("listaProductos", new ProductoDAO().listar());
			break;
		case "detalle_venta":
			int idV = Integer.parseInt(request.getParameter("idv"));
			request.setAttribute("detalles", new VentaDAO().listarDetallesPorVenta(idV));
			request.setAttribute("idVenta", idV);
			break;
		case "inicio":
		default:
			// No cargamos datos extra, solo mostramos el dashboard vacío
			break;
		}

		// 4. UN SOLO FORWARD AL FINAL
		// Enviamos el nombre de la página a cargar y despachamos
		request.setAttribute("paginaCargar", menu);
		request.getRequestDispatcher("vistas/admin.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}