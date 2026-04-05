package com.ventas.controller;

import java.io.IOException;

import com.ventas.dao.UsuarioDAO;
import com.ventas.model.Usuario;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UsuarioController")
public class UsuarioController extends HttpServlet{
	UsuarioDAO udao = new UsuarioDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String accion = request.getParameter("accion");
        if ("eliminar".equals(accion)) {
            udao.eliminar(Integer.parseInt(request.getParameter("id")));
        }
        response.sendRedirect("AdminPanel?menu=usuarios");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String accion = request.getParameter("accion");
        Usuario u = new Usuario();
        u.setNombre(request.getParameter("txtNombre"));
        u.setCorreo(request.getParameter("txtCorreo"));
        u.setPassword(request.getParameter("txtPass"));
        u.setRol(request.getParameter("txtRol"));

        if ("insertar".equals(accion)) {
            udao.insertar(u);
        }else if ("actualizar".equals(accion)) {
			u.setId(Integer.parseInt(request.getParameter("txtId")));
			udao.actualizar(u);
		}
        
        response.sendRedirect("AdminPanel?menu=usuarios");
    }
}
