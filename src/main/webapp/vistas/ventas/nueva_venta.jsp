<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<div class="header-seccion">
	<h3>⚡ Terminal de Ventas (POS)</h3>
</div>

<div class="main-card"
	style="margin-bottom: 20px; padding: 20px; background: #fff;">
	<c:if test="${param.error == 'stock'}">
		<div
			style="background: #f8d7da; color: #721c24; padding: 15px; border-radius: 4px; margin-bottom: 20px; border: 1px solid #f5c6cb;">
			<strong>⚠️ Stock Insuficiente:</strong> Solo quedan <strong>${param.max}</strong>
			unidades disponibles de este producto.
		</div>
	</c:if>
	<form action="VentaController" method="GET"
		style="display: flex; gap: 15px; align-items: flex-end;">
		<input type="hidden" name="accion" value="agregar">

		<div style="flex-grow: 2;">
			<label>Seleccionar Producto:</label> <select name="idp" required
				style="width: 100%; padding: 10px; border-radius: 4px; border: 1px solid #ccc;">
				<option value="">Buscar producto...</option>
				<c:forEach var="p" items="${listaProductos}">
					<option value="${p.id}" ${p.stock <= 0 ? 'disabled' : ''}>
						${p.nombre} - (Stock: ${p.stock}) ${p.stock <= 0 ? '[SIN STOCK]' : ''}
					</option>
				</c:forEach>
			</select>
		</div>

		<div style="width: 120px;">
			<label>Cantidad:</label> <input type="number" name="txtCantidad"
				value="1" min="1" required
				style="width: 100%; padding: 10px; border-radius: 4px; border: 1px solid #ccc;">
		</div>

		<button type="submit" class="btn-confirmar"
			style="width: auto; padding: 10px 25px;">➕ Agregar</button>
	</form>
</div>

<div class="main-card" style="padding: 0;">
	<table>
		<thead>
			<tr>
				<th>Item</th>
				<th>Producto</th>
				<th>Precio</th>
				<th>Cant.</th>
				<th>Subtotal</th>
				<th>Acción</th>
			</tr>
		</thead>
		<tbody>
			<c:set var="total" value="0" />
			<c:forEach var="item" items="${sessionScope.carrito}"
				varStatus="status">
				<tr>
					<td>${status.count}</td>
					<td><strong>${item.nombreProducto}</strong></td>
					<td>S/. ${item.precioUnitario}</td>
					<td>${item.cantidad}</td>
					<td>S/. ${item.precioUnitario * item.cantidad}</td>
					<td><a
						href="VentaController?accion=quitar&indice=${status.index}"
						style="color: red;">❌</a></td>
				</tr>
				<c:set var="total"
					value="${total + (item.precioUnitario * item.cantidad)}" />
			</c:forEach>
		</tbody>
	</table>
</div>

<div
	style="margin-top: 20px; display: flex; justify-content: space-between; align-items: center; background: #2c3e50; color: white; padding: 20px; border-radius: 8px;">
	<div>
		<h2 style="margin: 0;">TOTAL: S/. ${total}</h2>
	</div>
	<form action="VentaController" method="POST">
		<input type="hidden" name="accion" value="finalizar_venta"> <input
			type="hidden" name="totalVenta" value="${total}">
		<button type="submit" class="btn-confirmar"
			style="background: #27ae60; border: none; font-size: 1.1rem; padding: 12px 30px;"
			${empty sessionScope.carrito ? 'disabled' : ''}>🚀 Procesar
			Venta Final</button>
	</form>
</div>