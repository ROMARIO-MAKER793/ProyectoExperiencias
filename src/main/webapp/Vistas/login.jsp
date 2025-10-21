<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.odontocore.model.Usuario" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Iniciar Sesión - OdontoCore</title>

    <!-- Bootstrap 5 CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Google Font -->
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600&display=swap" rel="stylesheet">

    <style>
        :root{
            --bs-primary:#007c91;
            --bs-primary-hover:#005f6b;
        }
        body{
            height:100vh;
            display:flex;
            align-items:center;
            justify-content:center;
            background:linear-gradient(135deg, #e0f7fa 0%, #bbdefb 100%);
            font-family:'Inter', sans-serif;
            overflow:hidden;
        }
        .login-card{
            width:100%;
            max-width:400px;
            border:none;
            border-radius:1rem;
            box-shadow:0 10px 30px rgba(0,0,0,.10);
        }
        .login-card .card-header{
            background:transparent;
            border-bottom:none;
            text-align:center;
            padding-bottom:0;
        }
        .login-card .card-header h4{
            color:var(--bs-primary);
            font-weight:600;
        }
        .login-card .card-header p{
            font-size:.9rem;
            color:#555;
        }
        .form-control{
            border-radius:.5rem;
        }
        .form-control:focus{
            border-color:var(--bs-primary);
            box-shadow:0 0 0 .20rem rgba(0,124,145,.25);
        }
        .btn-primary{
            background-color:var(--bs-primary);
            border-color:var(--bs-primary);
            border-radius:.5rem;
            font-weight:600;
        }
        .btn-primary:hover{
            background-color:var(--bs-primary-hover);
            border-color:var(--bs-primary-hover);
        }
        /* iconos */
        .input-group-text{
            background:#fff;
            border-right:0;
        }
        .form-control.is-icon{
            border-left:0;
        }
    </style>
</head>
<body>

<div class="card login-card">
  <div class="card-header">
      <h4>OdontoCore</h4>
      <p>Acceso seguro para personal autorizado</p>
  </div>
  <div class="card-body">

    <form action="${pageContext.request.contextPath}/UsuarioServlet" method="post">
  <input type="hidden" name="accion" value="login">

  <!-- Campo Usuario -->
  <div class="mb-3">
    <label for="txtUsuario" class="form-label">Usuario</label>
    <div class="input-group">
      <span class="input-group-text"><svg width="18" height="18" fill="currentColor"><use href="#i-user"/></svg></span>
      <input type="text" id="txtUsuario" name="txtUsuario" class="form-control is-icon" required autofocus autocomplete="username">
    </div>
  </div>

  <!-- Campo Contraseña -->
  <div class="mb-3">
    <label for="txtPassword" class="form-label">Contraseña</label>
    <div class="input-group">
      <span class="input-group-text"><svg width="18" height="18" fill="currentColor"><use href="#i-lock"/></svg></span>
      <input type="password" id="txtPassword" name="txtPassword" class="form-control is-icon" required autocomplete="current-password">
    </div>
  </div>

  <div class="d-grid">
    <button type="submit" class="btn btn-primary">Ingresar</button>
  </div>

  <div class="text-center mt-3">
    <a href="#" class="text-decoration-none">¿Olvidaste tu contraseña?</a>
  </div>
</form>


<!-- Sprite SVG -->
<svg xmlns="http://www.w3.org/2000/svg" style="display:none;">
  <symbol id="i-user" viewBox="0 0 24 24"><path d="M12 12c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4 4 4zm0 2c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4z"/></symbol>
  <symbol id="i-lock" viewBox="0 0 24 24"><path d="M18 8h-1V6c0-2.76-2.24-5-5-5S7 3.24 7 6v2H6c-1.1 0-2 .9-2 2v10c0 1.1.9 2 2 2h12c1.1 0 2-.9 2-2V10c0-1.1-.9-2-2-2zm-6 9c-1.1 0-2-.9-2-2s.9-2 2-2 2 .9 2 2-.9 2-2 2zM9 8V6c0-1.66 1.34-3 3-3s3 1.34 3 3v2H9z"/></symbol>
</svg>

<!-- Bootstrap JS (opcional) -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

<%
  String mensajeError = (String) request.getAttribute("mensajeError");
  if (mensajeError != null) {
%>
<script>
Swal.fire({
  icon: 'error',
  title: 'Error de inicio de sesión',
  text: '<%= mensajeError %>',
  confirmButtonColor: '#007c91'
});
</script>
<% } %>

<%
  Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
  if (usuario != null && request.getParameter("loginExitoso") != null) {
%>
<script>
Swal.fire({
  icon: 'success',
  title: 'Bienvenido, <%= usuario.getNombreUsuario() %>!',
  text: 'Inicio de sesión exitoso',
  timer: 1500,
  showConfirmButton: false
});
</script>
<% } %>


</body>
</html>