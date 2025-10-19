<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.odontocore.model.Usuario" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestión de Usuarios - OdontoCore</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    <!-- SweetAlert2 -->
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

    <style>
        body {
            background-color: #f8f9fa;
        }
        h2 {
            color: #0d6efd;
            font-weight: 600;
        }
        .card {
            border-radius: 1rem;
        }
        .btn-success {
            background-color: #28a745;
            border-color: #28a745;
        }
        .btn-success:hover {
            background-color: #218838;
        }
        .table thead {
            background-color: #0d6efd;
            color: #fff;
        }
        .btn-warning {
            background-color: #ffc107;
            color: #212529;
        }
        .btn-warning:hover {
            background-color: #e0a800;
        }
        .btn-danger {
            background-color: #dc3545;
        }
        .btn-danger:hover {
            background-color: #c82333;
        }
    </style>
</head>
<body>

<div class="container py-4">
    <h2 class="mb-4 text-center">Gestión de Usuarios</h2>

    <!-- Botón agregar -->
    <div class="d-flex justify-content-end mb-3">
        <button class="btn btn-success" onclick="abrirModalAgregar();">
            <i class="bi bi-plus-circle me-1"></i> Agregar Usuario
        </button>
    </div>

    <!-- Tabla -->
    <div class="card shadow-sm">
        <div class="card-body">
            <table class="table table-bordered table-hover text-center align-middle">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Nombre de Usuario</th>
                    <th>Rol</th>
                    <th>ID Odontólogo</th>
                    <th>Acciones</th>
                </tr>
                </thead>
                <tbody>
                <%
                    List<Usuario> listaUsuarios = (List<Usuario>) request.getAttribute("listaUsuarios");
                    if (listaUsuarios != null && !listaUsuarios.isEmpty()) {
                        for (Usuario u : listaUsuarios) {
                %>
                    <tr>
                        <td><%= u.getIdUsuario() %></td>
                        <td><%= u.getNombreUsuario() %></td>
                        <td><%= u.getRol() %></td>
                        <td><%= u.getIdOdontologo() != null ? u.getIdOdontologo() : "--" %></td>
                        <td>
                            <button class="btn btn-warning btn-sm" 
                                onclick="abrirModalEdicion('<%=u.getIdUsuario()%>', '<%=u.getNombreUsuario()%>', '<%=u.getRol()%>', '<%=u.getIdOdontologo()%>')">
                                <i class="bi bi-pencil-square"></i> Editar
                            </button>
                            <button class="btn btn-danger btn-sm"
                                onclick="confirmarEliminacion(<%=u.getIdUsuario()%>)">
                                <i class="bi bi-trash"></i> Eliminar
                            </button>
                        </td>
                    </tr>
                <%
                        }
                    } else {
                %>
                    <tr>
                        <td colspan="5" class="text-muted">No hay usuarios registrados.</td>
                    </tr>
                <%
                    }
                %>
                </tbody>
            </table>
        </div>
    </div>
</div>

<!-- Modal agregar/editar -->
<div class="modal fade" id="modalAgregarUsuario" tabindex="-1" aria-labelledby="modalAgregarUsuarioLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content rounded-3 shadow">
            <div class="modal-header bg-primary text-white">
                <h5 class="modal-title" id="modalAgregarUsuarioLabel">Agregar Usuario</h5>
                <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Cerrar"></button>
            </div>
            <form action="<%= request.getContextPath() %>/UsuarioServlet" method="post" id="formUsuario">
                <div class="modal-body">
                    <input type="hidden" name="accion" value="registrar">
                    <input type="hidden" name="idUsuario" value="">

                    <div class="mb-3">
                        <label class="form-label">Nombre de Usuario</label>
                        <input type="text" name="nombreUsuario" class="form-control" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Contraseña</label>
                        <input type="password" name="password" class="form-control">
                        <small class="text-muted">Dejar en blanco si no desea cambiar la contraseña al editar.</small>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Rol</label>
                        <select name="rol" class="form-select" required>
                            <option value="">Seleccione un rol</option>
                            <option value="Administrador">Administrador</option>
                            <option value="Odontologo">Odontólogo</option>
                        </select>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">ID Odontólogo (si aplica)</label>
                        <input type="number" name="idOdontologo" class="form-control" placeholder="Opcional" min="1">
                    </div>
                </div>

                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                    <button type="submit" class="btn btn-primary">Guardar Usuario</button>
                </div>
            </form>
        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<script>
function abrirModalAgregar() {
    var modal = new bootstrap.Modal(document.getElementById('modalAgregarUsuario'));
    modal.show();
    document.getElementById('modalAgregarUsuarioLabel').innerText = 'Agregar Usuario';
    document.querySelector('input[name="accion"]').value = 'registrar';
    document.querySelector('input[name="idUsuario"]').value = '';
    document.querySelector('input[name="nombreUsuario"]').value = '';
    document.querySelector('input[name="password"]').value = '';
    document.querySelector('select[name="rol"]').value = '';
    document.querySelector('input[name="idOdontologo"]').value = '';
}

function abrirModalEdicion(id, nombreUsuario, rol, idOdontologo) {
    var modal = new bootstrap.Modal(document.getElementById('modalAgregarUsuario'));
    modal.show();
    document.getElementById('modalAgregarUsuarioLabel').innerText = 'Editar Usuario';
    document.querySelector('input[name="accion"]').value = 'actualizar';
    document.querySelector('input[name="idUsuario"]').value = id;
    document.querySelector('input[name="nombreUsuario"]').value = nombreUsuario;
    document.querySelector('input[name="password"]').value = '';
    document.querySelector('select[name="rol"]').value = rol;
    document.querySelector('input[name="idOdontologo"]').value = idOdontologo != null ? idOdontologo : '';
}

// SweetAlert2 eliminar
function confirmarEliminacion(idUsuario) {
    Swal.fire({
        title: '¿Estás seguro?',
        text: "¡No podrás revertir esto!",
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#dc3545',
        cancelButtonColor: '#6c757d',
        confirmButtonText: 'Sí, eliminar',
        cancelButtonText: 'Cancelar'
    }).then((result) => {
        if (result.isConfirmed) {
            window.location.href = '<%= request.getContextPath() %>/UsuarioServlet?accion=eliminar&id=' + idUsuario;
        }
    });
}

// Mensajes de éxito/error
<% if(request.getAttribute("mensajeExito") != null) { %>
    Swal.fire({
        icon: 'success',
        title: '¡Éxito!',
        text: '<%= request.getAttribute("mensajeExito") %>',
        confirmButtonColor: '#0d6efd'
    });
<% } %>
<% if(request.getAttribute("mensajeError") != null) { %>
    Swal.fire({
        icon: 'error',
        title: '¡Error!',
        text: '<%= request.getAttribute("mensajeError") %>',
        confirmButtonColor: '#dc3545'
    });
<% } %>
</script>
</body>
</html>
