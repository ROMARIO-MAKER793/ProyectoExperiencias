<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%@ page import="com.odontocore.model.Usuario" %>
<%
    HttpSession sesion = request.getSession(false);
    Usuario usuario = (sesion != null) ? (Usuario) sesion.getAttribute("usuarioLogueado") : null;

    if (usuario == null) {
        response.sendRedirect(request.getContextPath() + "/Vistas/index.jsp");
        return;
    }
%>

<%
    // Obtenemos el contexto base de la aplicación
    String base = request.getContextPath();
%>

<%
response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
response.setHeader("Pragma", "no-cache");
response.setDateHeader("Expires", 0);
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Panel Administrativo - OdontoCore</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        /* --- ESTILOS GENERALES --- */
        body {
            margin: 0;
            background-color: #f5f7fa;
            font-family: 'Poppins', sans-serif;
            overflow: hidden;
        }

        /* --- SIDEBAR --- */
        #sidebar {
            position: fixed;
            top: 0;
            left: 0;
            height: 100vh;
            width: 250px;
            background-color: #003366; /* Azul dental profesional */
            color: white;
            transition: width 0.3s ease;
            overflow-x: hidden;
            z-index: 100;
        }

        #sidebar.collapsed {
            width: 70px;
        }

        #sidebar .sidebar-header {
            padding: 20px;
            background-color: #002244;
            text-align: center;
            font-weight: bold;
            font-size: 1.2rem;
        }

        #sidebar ul {
            list-style: none;
            padding: 0;
            margin: 0;
        }

        #sidebar ul li {
            padding: 15px 20px;
        }

        #sidebar ul li a {
            color: white;
            text-decoration: none;
            display: flex;
            align-items: center;
            gap: 10px;
            font-size: 1rem;
        }

        #sidebar ul li a:hover {
            background-color: #004080;
            border-radius: 8px;
        }

        #sidebar ul li a span.emoji {
            font-size: 1.3rem;
        }

        /* --- CONTENIDO PRINCIPAL --- */
        #main-content {
            margin-left: 250px;
            transition: margin-left 0.3s ease;
            height: 100vh;
            display: flex;
            flex-direction: column;
        }

        #sidebar.collapsed + #main-content {
            margin-left: 70px;
        }

        .topbar {
            background-color: white;
            padding: 15px 25px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            display: flex;
            align-items: center;
            justify-content: space-between;
        }

        .topbar h5 {
            margin: 0;
            color: #003366;
        }

        iframe {
            flex: 1;
            border: none;
            width: 100%;
            background-color: #f9f9f9;
        }

        /* --- BOTÓN TOGGLE --- */
        #toggle-btn {
            cursor: pointer;
            color: #003366;
            font-size: 1.5rem;
        }
    </style>
</head>
<body>
    <!-- SIDEBAR -->
    <div id="sidebar">
        <div class="sidebar-header">
            🦷 <span style="font-size:1rem;">OdontoCore</span>
        </div>
        <ul>
            <li><a href="#" onclick="loadPage('<%= base %>/Vistas/admin/inicioAdmin.jsp')"><span class="emoji">🏠</span> <span class="label">Inicio</span></a></li>
            <li><a href="<%= request.getContextPath() %>/UsuarioServlet?accion=listar" target="contentFrame"><span class="emoji">👤</span> <span class="label">Usuarios</span></a></li>
            <li><a href="<%= request.getContextPath() %>/OdontologoServlet?accion=listar" target="contentFrame"><span class="emoji">🦷</span> <span class="label">Odontólogos</span></a></li>
            <li><a href="<%= request.getContextPath() %>/PacienteServlet?accion=listar" target="contentFrame"><span class="emoji">👩‍⚕️</span> <span class="label">Pacientes</span></a></li>
            <li><a href="<%= request.getContextPath() %>/ServicioServlet?accion=listar" target="contentFrame"><span class="emoji">👩‍⚕️</span> <span class="label">Servicio</span></a></li>  
            <li><a href="<%= request.getContextPath() %>/CitaServlet?accion=listar" target="contentFrame"><span class="emoji">📅</span> <span class="label">Citas</span></a></li>
            <li><a href="<%= request.getContextPath() %>/Vistas/pago/gestionarPagos.jsp')"><span class="emoji">🧾</span> <span class="label">Reportes</span></a></li>
            <li><a href="#" onclick="loadPage('<%= base %>/Vistas/admin/configuracion.jsp')"><span class="emoji">⚙️</span> <span class="label">Configuración</span></a></li>
            <li><a href="<%= request.getContextPath() %>/UsuarioServlet?accion=logout" id="btnLogout"><span class="emoji">🚪</span> <span class="label">Cerrar sesión</span></a></li>
        </ul>
    </div>

    <!-- CONTENIDO PRINCIPAL -->
    <div id="main-content">
        <div class="topbar">
            <div id="toggle-btn">☰</div>
            <h5>Panel de Administración</h5>
        </div>
        <iframe id="contentFrame" name="contentFrame" src="inicioAdmin.jsp"></iframe>
    </div>

    <script>
        const sidebar = document.getElementById('sidebar');
        const toggleBtn = document.getElementById('toggle-btn');
        const contentFrame = document.getElementById('contentFrame');

        toggleBtn.addEventListener('click', () => {
            sidebar.classList.toggle('collapsed');
        });

        function loadPage(page) {
            contentFrame.src = page;
        }
    </script>
    
<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
<script>
document.getElementById('btnLogout').addEventListener('click', function(e) {
    e.preventDefault(); // evita que se siga el enlace inmediatamente
    Swal.fire({
        title: '¿Cerrar sesión?',
        text: "¿Seguro que quieres salir del sistema?",
        icon: 'warning',
        showCancelButton: true,
        confirmButtonText: 'Sí, salir',
        cancelButtonText: 'Cancelar'
    }).then((result) => {
        if (result.isConfirmed) {
            window.location.href = this.href; // usa la ruta absoluta que ya tenías
        }
    });
});
</script>

    
</body>
</html>
