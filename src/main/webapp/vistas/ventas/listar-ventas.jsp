<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<h3>Historial de Ventas Realizadas</h3>
<p>Reporte detallado para el control de ingresos.</p>

<table>
    <thead>
        <tr>
            <th>ID Venta</th>
            <th>Fecha y Hora</th>
            <th>Vendedor</th>
            <th>Total Facturado</th>
            <th>Acciones</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="v" items="${misVentas}">
            <tr>
                <td># ${v.id}</td>
                <td>${v.fecha}</td>
                <td>${v.nombreUsuario}</td> <%-- Aquí podrías usar v.nombreUsuario --%>
                <td><strong>S/. ${v.total}</strong></td>
                <td>
                    <a href="AdminPanel?menu=detalle_venta&idv=${v.id}">Ver Detalle</a>
                </td>
                <td>
                	<a href="GenerarPdfController?idv=${v.id}"> Generar Boleta</a>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>