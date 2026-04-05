<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<div class="header-seccion"
	style="display: flex; justify-content: space-between; align-items: center;">
	<h3>Inventario de Productos</h3>
	<a href="AdminPanel?menu=nuevo_prod" class="btn-confirmar"
		style="width: auto; padding: 10px 20px;">+ Agregar Producto</a>
</div>
<c:if test="${param.msj == 'agregado'}">
	<div
		style="background: #d4edda; color: #155724; padding: 10px; border-radius: 4px; margin-bottom: 15px; border: 1px solid #c3e6cb;">
		✅ Producto añadido al carrito correctamente.</div>
</c:if>
<table>
	<thead>
		<tr>
			<th>ID</th>
			<th>Producto</th>
			<th>Precio</th>
			<th>Stock</th>
			<th>Acciones</th>
		</tr>
	</thead>
	<tbody>
		<c:forEach var="p" items="${misProductos}">
			<tr>
				<td>${p.id}</td>
				<td>${p.nombre}</td>
				<td>S/. ${p.precio}</td>
				<td>${p.stock}</td>
				<td><a href="AdminPanel?menu=editar_prod&id=${p.id}"
					style="color: blue;">Editar</a> | <a
					href="ProductoController?accion=eliminar&id=${p.id}"
					onclick="return confirm('¿Eliminar producto?')" style="color: red;">Borrar</a>
					| <a
					href="VentaController?accion=agregar&idp=${p.id}&txtCantidad=1&origen=productos"
					class="btn-vender"> 🛒 Agregar </a></td>
			</tr>
		</c:forEach>
	</tbody>
</table>