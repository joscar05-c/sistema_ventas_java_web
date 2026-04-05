package com.ventas.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.ventas.dao.CategoriaDAO;
import com.ventas.model.Categoria;

/**
 * Servlet implementation class CategoriasControlller
 */
@WebServlet("/CategoriasController")
public class CategoriasController extends HttpServlet {
	CategoriaDAO cdao = new CategoriaDAO();
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CategoriasController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String accion = request.getParameter("accion");
        if ("eliminar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            new CategoriaDAO().eliminar(id);
            response.sendRedirect("AdminPanel?menu=categorias");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String accion = request.getParameter("accion");
        String nombre = request.getParameter("txtNombre");
        CategoriaDAO dao = new CategoriaDAO();

        if ("insertar".equals(accion)) {
            Categoria c = new Categoria();
            c.setNombre(nombre);
            dao.insertar(c);
        } else if ("actualizar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("txtId"));
            Categoria c = new Categoria(id, nombre);
            dao.actualizar(c);
        }
        response.sendRedirect("AdminPanel?menu=categorias");
    }

}
