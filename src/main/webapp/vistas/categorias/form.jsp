<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<div class="form-container">
    <h3>${categoria != null ? "Editar" : "Nueva"} Categoría</h3>
    <form action="CategoriasController" method="POST">
        <input type="hidden" name="txtId" value="${categoria.id}">
        
        <label>Nombre de la Categoría:</label>
        <input type="text" name="txtNombre" value="${categoria.nombre}" required>
        
        <button type="submit" name="accion" value="${categoria != null ? 'actualizar' : 'insertar'}" class="btn-confirmar">
            ${categoria != null ? "Guardar Cambios" : "Registrar"}
        </button>
    </form>
</div>