<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.odontocore.model.Odontologo" %>

<%
    List<Odontologo> listaOdontologos = (List<Odontologo>) request.getAttribute("listaOdontologos");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Gestión de Odontólogos - OdontoCore</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    <!-- SweetAlert2 -->
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

    <style>
        body {
            background-color: #f8f9fa;
            font-family: 'Segoe UI', sans-serif;
        }
        .title {
            font-size: 1.5rem;
            font-weight: 600;
            color: #0d6efd;
        }
        .table thead {
            background-color: #0d6efd;
            color: #fff;
        }
        .table-hover tbody tr:hover {
            background-color: #e9f2ff;
        }
        .btn-primary {
            background-color: #0d6efd;
            border: none;
        }
        .btn-primary:hover {
            background-color: #0b5ed7;
        }
        .btn-success {
            background-color: #198754;
        }
        .btn-success:hover {
            background-color: #157347;
        }
        .btn-warning {
            background-color: #ffc107;
            color: #212529;
        }
        .btn-warning:hover {
            background-color: #e0a800;
        }
        .card {
            border-radius: 1rem;
            box-shadow: 0 0 15px rgba(0,0,0,0.05);
        }
        .modal-header {
            background-color: #0d6efd;
            color: white;
        }
    </style>
</head>
<body>

<div class="container py-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h3 class="title"><i class="bi bi-person-badge-fill me-1"></i> Gestión de Odontólogos</h3>
        <button class="btn btn-success" onclick="abrirModalAgregar();">
            <i class="bi bi-plus-circle me-1"></i> Agregar Odontólogo
        </button>
    </div>

    <div class="table-responsive card p-3">
        <table class="table table-hover align-middle text-center">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nombres</th>
                    <th>Apellidos</th>
                    <th>Especialidad</th>
                    <th>Activo</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <%
                    if (listaOdontologos != null && !listaOdontologos.isEmpty()) {
                        for (Odontologo o : listaOdontologos) {
                %>
                <tr>
                    <td><%= o.getIdOdontologo() %></td>
                    <td><%= o.getNombres() %></td>
                    <td><%= o.getApellidos() %></td>
                    <td><%= o.getEspecialidad() %></td>
                    <td><%= o.isActivo() ? "Sí" : "No" %></td>
                    <td>
                        <button class="btn btn-warning btn-sm" 
                            onclick="abrirModalEdicion('<%= o.getIdOdontologo() %>', '<%= o.getNombres() %>', '<%= o.getApellidos() %>', '<%= o.getEspecialidad() %>', '<%= o.isActivo() %>')">
                            <i class="bi bi-pencil-square"></i> Editar
                        </button>
                    </td>
                </tr>
                <%
                        }
                    } else {
                %>
                <tr>
                    <td colspan="6" class="text-center text-muted">No hay odontólogos registrados</td>
                </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>

<!-- Modal Agregar/Editar -->
<div class="modal fade" id="modalOdontologo" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog">
        <form action="OdontologoServlet" method="post" class="modal-content" id="formOdontologo">
            <div class="modal-header">
                <h5 class="modal-title" id="modalOdontologoLabel">Agregar Odontólogo</h5>
                <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Cerrar"></button>
            </div>
            <div class="modal-body">
                <input type="hidden" name="accion" value="registrar">
                <input type="hidden" name="idOdontologo" value="">

                <div class="mb-3"><label>Nombres</label><input type="text" name="nombres" class="form-control" required></div>
                <div class="mb-3"><label>Apellidos</label><input type="text" name="apellidos" class="form-control" required></div>
                <div class="mb-3"><label>Especialidad</label><input type="text" name="especialidad" class="form-control" required></div>
                <div class="mb-3 form-check">
                    <input type="checkbox" name="activo" class="form-check-input" checked>
                    <label class="form-check-label">Activo</label>
                </div>
            </div>
            <div class="modal-footer">
                <button type="submit" class="btn btn-primary">Guardar</button>
                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
            </div>
        </form>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<script>
function abrirModalAgregar() {
    document.getElementById('modalOdontologoLabel').innerText = 'Agregar Odontólogo';
    document.querySelector('input[name="accion"]').value = 'registrar';
    document.querySelector('input[name="idOdontologo"]').value = '';
    document.querySelector('input[name="nombres"]').value = '';
    document.querySelector('input[name="apellidos"]').value = '';
    document.querySelector('input[name="especialidad"]').value = '';
    document.querySelector('input[name="activo"]').checked = true;
    new bootstrap.Modal(document.getElementById('modalOdontologo')).show();
}

function abrirModalEdicion(id, nombres, apellidos, especialidad, activo) {
    document.getElementById('modalOdontologoLabel').innerText = 'Editar Odontólogo';
    document.querySelector('input[name="accion"]').value = 'actualizar';
    document.querySelector('input[name="idOdontologo"]').value = id;
    document.querySelector('input[name="nombres"]').value = nombres;
    document.querySelector('input[name="apellidos"]').value = apellidos;
    document.querySelector('input[name="especialidad"]').value = especialidad;
    document.querySelector('input[name="activo"]').checked = (activo === 'true' || activo === true);
    new bootstrap.Modal(document.getElementById('modalOdontologo')).show();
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
