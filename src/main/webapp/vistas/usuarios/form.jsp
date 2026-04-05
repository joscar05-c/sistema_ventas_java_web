<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<div class="form-container" style="width: 450px;">
    <h3>${usuario != null ? "Editar Perfil de Usuario" : "Registrar Nuevo Usuario"}</h3>
    
    <form action="UsuarioController" method="POST">
        <%-- Campo oculto para el ID si es edición --%>
        <input type="hidden" name="txtId" value="${usuario.id}">
        
        <label>Nombre Completo:</label>
        <input type="text" name="txtNombre" value="${usuario.nombre}" required placeholder="Ej: Juan Pérez">
        
        <label>Correo Electrónico:</label>
        <input type="email" name="txtCorreo" value="${usuario.correo}" required placeholder="correo@ejemplo.com">
        
        <label>Contraseña:</label>
        <input type="password" name="txtPass" value="${usuario.password}" required>
        
        <label>Rol en el Sistema:</label>
        <select name="txtRol" required style="width: 100%; padding: 8px; margin-bottom: 15px;">
            <option value="VENDEDOR" ${usuario.rol == 'VENDEDOR' ? 'selected' : ''}>Vendedor</option>
            <option value="ADMIN" ${usuario.rol == 'ADMIN' ? 'selected' : ''}>Administrador</option>
        </select>
        
        <button type="submit" name="accion" value="${usuario != null ? 'actualizar' : 'insertar'}" class="btn-confirmar">
            ${usuario != null ? "Guardar Cambios" : "Crear Usuario"}
        </button>
        
        <a href="AdminPanel?menu=usuarios" style="display:block; text-align:center; margin-top:10px; color: #7f8c8d; text-decoration:none;">
            Cancelar y Volver
        </a>
    </form>
</div>