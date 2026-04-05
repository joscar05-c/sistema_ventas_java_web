package com.ventas.controller;

import java.io.IOException;

import com.ventas.dao.UsuarioDAO;
import com.ventas.model.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Login")
public class LoginController extends HttpServlet {
    UsuarioDAO udao = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Si alguien entra a /Login por la URL, lo mandamos al archivo JSP del formulario
        request.getRequestDispatcher("vistas/login.jsp").forward(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String correo = request.getParameter("txtCorreo");
        String pass = request.getParameter("txtPass");

        Usuario user = udao.validar(correo, pass);

        if (user.getId() > 0) {
            // Creamos la sesión (Criterio: Seguridad y persistencia de estado)
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogueado", user);
            response.sendRedirect("AdminPanel"); // Vamos al Sidebar
        } else {
            response.sendRedirect("login.jsp?error=1");
        }
    }
}