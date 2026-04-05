<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<div class="login-box">
    <h2>Sistema de Ventas</h2>
    <form action="Login" method="POST">
        <label>Correo Electrónico:</label>
        <input type="email" name="txtCorreo" required>
        
        <label>Contraseña:</label>
        <input type="password" name="txtPass" required>
        
        <button type="submit">Ingresar</button>
    </form>
</div>
</body>
</html>