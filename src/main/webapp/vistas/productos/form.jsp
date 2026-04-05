<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<div class="form-container" style="width: 400px;">
    <h3>${producto != null ? "Editar" : "Nuevo"} Producto</h3>
    <form action="Productos" method="POST">
        <input type="hidden" name="txtId" value="${producto.id}">
        
        <label>Nombre del Producto:</label>
        <input type="text" name="txtNombre" value="${producto.nombre}" required>
        
        <label>Precio de Venta:</label>
        <input type="number" step="0.01" name="txtPrecio" value="${producto.precio}" required min="0.1">
        
        <label>Stock Inicial:</label>
        <input type="number" name="txtStock" value="${producto.stock}" required min="0">
        
        <label>Categoría:</label>
        <select name="txtIdCat" required style="width: 100%; padding: 8px; margin-bottom: 15px;">
            <option value="">Seleccione una categoría...</option>
            <c:forEach var="cat" items="${listaCategorias}">
                <option value="${cat.id}" ${producto.idCategoria == cat.id ? 'selected' : ''}>
                    ${cat.nombre}
                </option>
            </c:forEach>
        </select>
        
        <button type="submit" name="accion" value="${producto != null ? 'actualizar' : 'insertar'}" class="btn-confirmar">
            ${producto != null ? "Actualizar Producto" : "Guardar Producto"}
        </button>
    </form>
</div>