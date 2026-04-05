<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<h3>📋 Detalle de la Venta #${idVenta}</h3>
<table>
	<thead>
		<tr>
			<th>Producto</th>
			<th>Precio Unitario</th>
			<th>Cantidad</th>
			<th>Subtotal</th>
		</tr>
	</thead>
	<tbody>
		<c:set var="total" value="0" />
		<c:forEach var="d" items="${detalles}">
			<tr>
				<td>${d.nombreProducto}</td>
				<td>S/. ${d.precioUnitario}</td>
				<td>${d.cantidad}</td>
				<td>S/. ${d.precioUnitario * d.cantidad}</td>
			</tr>
			<c:set var="total" value="${total + (d.precioUnitario * d.cantidad)}" />
		</c:forEach>
	</tbody>
</table>
<h4>TOTAL FINAL: S/. ${total}</h4>
<a href="AdminPanel?menu=ventas" class="btn-confirmar"
	style="width: auto; padding: 10px;">Volver al Historial</a>