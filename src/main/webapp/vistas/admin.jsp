<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Panel de Administración</title>
<style>
h2 {
	color: #333;
}

table {
	width: 100%;
	border-collapse: collapse;
	background: white;
	box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
}

th, td {
	padding: 12px;
	text-align: left;
	border-bottom: 1px solid #ddd;
}

th {
	background-color: #2c3e50;
	color: white;
}

tr:hover {
	background-color: #f1f1f1;
}

.btn-vender {
	background-color: #27ae60;
	color: white;
	padding: 8px 12px;
	text-decoration: none;
	border-radius: 4px;
}

body {
	display: flex;
	margin: 0;
	font-family: sans-serif;
}
/* Sidebar */
.sidebar {
	width: 250px;
	height: 100vh;
	background: #2c3e50;
	color: white;
	padding: 20px;
}

.sidebar a {
	display: block;
	color: white;
	padding: 10px;
	text-decoration: none;
	border-bottom: 1px solid #34495e;
}

.sidebar a:hover {
	background: #34495e;
}
/* Contenido */
.content {
	flex-grow: 1;
	padding: 20px;
	background: #ecf0f1;
}

.header {
	background: white;
	padding: 15px;
	box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
}

.form-container {
	width: 300px;
	margin: auto;
	padding: 20px;
	border: 1px solid #ccc;
	border-radius: 8px;
}

input {
	width: 100%;
	padding: 8px;
	margin-top: 5px;
	margin-bottom: 15px;
	display: block;
}

.btn-confirmar {
	background: #2980b9;
	color: white;
	border: none;
	padding: 10px;
	width: 100%;
	cursor: pointer;
}

.main-card {
	background-color: white;
	padding: 20px;
	border-radius: 8px;
	box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
	margin-top: 20px;
}
</style>
</head>
<body>
	<%
	if (session.getAttribute("usuarioLogueado") == null) {
		response.sendRedirect("login.jsp");
	}
	%>
	<div class="sidebar">
		<h3 style="text-align: center; color: #ecf0f1;">🛒 Ventas App</h3>
		<hr>

		<p
			style="color: #95a5a6; font-size: 0.8rem; margin-left: 10px; margin-top: 20px;">OPERACIONES</p>
		<a href="AdminPanel?menu=nueva_venta"
			class="${paginaCargar == 'nueva_venta' ? 'active' : ''}"> ⚡ Nueva
			Venta (POS) </a> <a href="AdminPanel?menu=ventas"
			class="${paginaCargar == 'ventas' ? 'active' : ''}"> 💰 Historial
			de Ventas </a>

		<p
			style="color: #95a5a6; font-size: 0.8rem; margin-left: 10px; margin-top: 20px;">ADMINISTRACIÓN</p>
		<a href="AdminPanel?menu=productos"
			class="${paginaCargar == 'productos' ? 'active' : ''}"> 📦
			Inventario / Productos </a> <a href="AdminPanel?menu=categorias"
			class="${paginaCargar == 'categorias' ? 'active' : ''}"> 🏷️
			Categorías </a> <a href="AdminPanel?menu=usuarios"
			class="${paginaCargar == 'usuarios' ? 'active' : ''}"> 👥
			Usuarios del Sistema </a>

		<hr>
		<a href="Logout" style="color: #e74c3c; margin-top: 50px;">🚪
			Cerrar Sesión</a>
	</div>

	<div class="content">
		<div class="header">
			<h2>Panel Administrativo</h2>
		</div>

		<div class="main-card">
			<c:choose>
				<%-- Solo si el menú es exactamente 'productos' --%>
				<c:when test="${paginaCargar == 'productos'}">
					<jsp:include page="productos/listar-productos.jsp" />
				</c:when>
				<c:when
					test="${paginaCargar == 'nuevo_prod' || paginaCargar == 'editar_prod'}">
					<jsp:include page="productos/form.jsp" />
				</c:when>
				<c:when test="${paginaCargar == 'categorias'}">
					<jsp:include page="categorias/listar.jsp" />
				</c:when>
				<c:when
					test="${paginaCargar == 'nueva_cat' || paginaCargar == 'editar_cat'}">
					<jsp:include page="categorias/form.jsp" />
				</c:when>
				<c:when test="${paginaCargar == 'usuarios'}">
					<jsp:include page="usuarios/listar.jsp" />
				</c:when>
				<c:when
					test="${paginaCargar == 'nuevo_user' || paginaCargar == 'editar_user'}">
					<jsp:include page="usuarios/form.jsp" />
				</c:when>
				<c:when test="${paginaCargar == 'nueva_venta'}">
					<jsp:include page="ventas/nueva_venta.jsp" />
				</c:when>
				<c:when test="${paginaCargar == 'vender'}">
					<jsp:include page="ventas/formulario-venta.jsp" />
				</c:when>

				<c:when test="${paginaCargar == 'ventas'}">
					<jsp:include page="ventas/listar-ventas.jsp" />
				</c:when>
				<c:when test="${paginaCargar == 'detalle_venta'}">
					<jsp:include page="ventas/detalle.jsp"/>
				</c:when>
				<%-- Si es 'inicio' o cualquier otra cosa, mostramos bienvenida --%>
				<c:otherwise>
					<h3>¡Bienvenido al Sistema, ${usuarioLogueado.nombre}!</h3>
					<p>Selecciona una opción del menú de la izquierda para
						gestionar el sistema.</p>
				</c:otherwise>
			</c:choose>
		</div>
	</div>
</body>
</html>