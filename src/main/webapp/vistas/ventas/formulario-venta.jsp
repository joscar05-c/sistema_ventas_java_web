<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Solo el contenido del formulario --%>
<div class="form-container">
    <h3>Registrar Venta de: ${prod.nombre}</h3>
    <p>Precio Unitario: <strong>S/. ${prod.precio}</strong></p>
    <p>Stock disponible: ${prod.stock} unidades</p>

    <form action="Ventas" method="POST">
        <input type="hidden" name="accion" value="finalizar">
        <input type="hidden" name="txtIdP" value="${prod.id}">
        <input type="hidden" name="txtPrecio" value="${prod.precio}">

        <label>Cantidad a vender:</label>
        <input type="number" name="txtCantidad" min="1" max="${prod.stock}" required 
               placeholder="Ej: 5" style="padding: 8px; width: 90%;">
        
        <br><br>
        <button type="submit" class="btn-confirmar">Confirmar Venta</button>
        <a href="AdminPanel?menu=productos" style="display:block; text-align:center; margin-top:10px; color:gray;">Cancelar</a>
    </form>
</div>