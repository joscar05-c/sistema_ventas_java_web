<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<div class="header-seccion" style="display: flex; justify-content: space-between; align-items: center;">
	<h3>Lista de Usuarios / Vendedores</h3>
	<a href="AdminPanel?menu=nuevo_user" class="btn-confirmar"
		style="width: auto; padding: 10px 20px;">+ Nuevo Usuario</a>
</div>

<table>
	<thead>
		<tr>
			<th>ID</th>
			<th>Nombre</th>
			<th>Correo</th>
			<th>Rol</th>
			<th>Acciones</th>
		</tr>
	</thead>
	<tbody>
		<c:forEach var="u" items="${listaUsuarios}">
			<tr>
				<td>${u.id}</td>
				<td>${u.nombre}</td>
				<td>${u.correo}</td>
				<td>${u.rol}</td>
				<td><a href="AdminPanel?menu=editar_user&id=${u.id}">Editar</a>
					| <a href="UsuarioController?accion=eliminar&id=${u.id}"
					onclick="return confirm('¿Eliminar?')">Borrar</a></td>
			</tr>
		</c:forEach>
	</tbody>
</table>