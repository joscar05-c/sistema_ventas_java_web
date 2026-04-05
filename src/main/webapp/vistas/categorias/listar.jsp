<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<div class="header-seccion" style="display: flex; justify-content: space-between; align-items: center;">
    <h3>Gestión de Categorías</h3>
    <a href="AdminPanel?menu=nueva_cat" class="btn-confirmar" style="width: auto; padding: 10px 20px;">+ Nueva Categoría</a>
</div>

<table>
    <thead>
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Acciones</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="cat" items="${listaCats}">
            <tr>
                <td>${cat.id}</td>
                <td>${cat.nombre}</td>
                <td>
                    <a href="AdminPanel?menu=editar_cat&id=${cat.id}" style="color: blue;">Editar</a> | 
                    <a href="CategoriasController?accion=eliminar&id=${cat.id}" 
                       onclick="return confirm('¿Seguro de eliminar?')" style="color: red;">Eliminar</a>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>