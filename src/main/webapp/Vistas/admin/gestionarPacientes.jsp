<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.odontocore.model.Paciente" %>

<%
    List<Paciente> listaPacientes = (List<Paciente>) request.getAttribute("listaPacientes");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Gestión de Pacientes</title>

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
        .modal-header {
            background-color: #0d6efd;
            color: white;
        }
        .card {
            border-radius: 1rem;
            box-shadow: 0 0 15px rgba(0,0,0,0.05);
        }
    </style>
</head>
<body>

<div class="container py-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h3 class="title"><i class="bi bi-person-lines-fill me-1"></i> Gestión de Pacientes</h3>
        <button class="btn btn-primary" onclick="abrirModalAgregar();">
            <i class="bi bi-plus-circle me-1"></i> Registrar Paciente
        </button>
    </div>

    <div class="table-responsive card p-3">
        <table class="table table-hover align-middle text-center">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>DNI</th>
                    <th>Nombres</th>
                    <th>Apellidos</th>
                    <th>Teléfono</th>
                    <th>Email</th>
                    <th>Fecha Registro</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <%
                    if (listaPacientes != null && !listaPacientes.isEmpty()) {
                        for (Paciente p : listaPacientes) {
                %>
                <tr>
                    <td><%= p.getIdPaciente() %></td>
                    <td><%= p.getDni() %></td>
                    <td><%= p.getNombres() %></td>
                    <td><%= p.getApellidos() %></td>
                    <td><%= p.getTelefono() %></td>
                    <td><%= p.getEmail() %></td>
                    <td><%= p.getFechaRegistro() %></td>
                    <td>
                        <button class="btn btn-warning btn-sm" 
                            onclick="abrirModalEditar('<%=p.getIdPaciente()%>', '<%=p.getDni()%>', '<%=p.getNombres()%>', '<%=p.getApellidos()%>', '<%=p.getTelefono()%>', '<%=p.getEmail()%>')">
                            <i class="bi bi-pencil-square"></i> Editar
                        </button>
                        <button class="btn btn-danger btn-sm" onclick="confirmarEliminacion(<%=p.getIdPaciente()%>)">
                            <i class="bi bi-trash"></i> Eliminar
                        </button>
                    </td>
                </tr>
                <%
                        }
                    } else {
                %>
                <tr>
                    <td colspan="8" class="text-center text-muted">No hay pacientes registrados</td>
                </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>

<!-- Modal Agregar -->
<div class="modal fade" id="modalAgregar" tabindex="-1" aria-hidden="true">
  <div class="modal-dialog">
    <form action="PacienteServlet?accion=registrar" method="post" class="modal-content" id="formAgregar">
      <div class="modal-header">
        <h5 class="modal-title">Registrar Paciente</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
      </div>
      <div class="modal-body">
        <div class="mb-3"><label>DNI</label><input type="text" name="dni" class="form-control" required></div>
        <div class="mb-3"><label>Nombres</label><input type="text" name="nombres" class="form-control" required></div>
        <div class="mb-3"><label>Apellidos</label><input type="text" name="apellidos" class="form-control" required></div>
        <div class="mb-3"><label>Teléfono</label><input type="text" name="telefono" class="form-control" required></div>
        <div class="mb-3"><label>Email</label><input type="email" name="email" class="form-control"></div>
      </div>
      <div class="modal-footer">
        <button type="submit" class="btn btn-primary">Registrar</button>
        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
      </div>
    </form>
  </div>
</div>

<!-- Modal Editar -->
<div class="modal fade" id="modalEditar" tabindex="-1" aria-hidden="true">
  <div class="modal-dialog">
    <form action="PacienteServlet?accion=actualizar" method="post" class="modal-content" id="formEditar">
      <div class="modal-header">
        <h5 class="modal-title">Editar Paciente</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
      </div>
      <div class="modal-body">
        <input type="hidden" id="editIdPaciente" name="idPaciente">
        <div class="mb-3"><label>DNI</label><input type="text" id="editDni" name="dni" class="form-control" required></div>
        <div class="mb-3"><label>Nombres</label><input type="text" id="editNombres" name="nombres" class="form-control" required></div>
        <div class="mb-3"><label>Apellidos</label><input type="text" id="editApellidos" name="apellidos" class="form-control" required></div>
        <div class="mb-3"><label>Teléfono</label><input type="text" id="editTelefono" name="telefono" class="form-control" required></div>
        <div class="mb-3"><label>Email</label><input type="email" id="editEmail" name="email" class="form-control"></div>
      </div>
      <div class="modal-footer">
        <button type="submit" class="btn btn-primary">Actualizar</button>
        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
      </div>
    </form>
  </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<script>
function abrirModalAgregar() {
    var modal = new bootstrap.Modal(document.getElementById('modalAgregar'));
    modal.show();
}

function abrirModalEditar(id, dni, nombres, apellidos, telefono, email) {
    document.getElementById('editIdPaciente').value = id;
    document.getElementById('editDni').value = dni;
    document.getElementById('editNombres').value = nombres;
    document.getElementById('editApellidos').value = apellidos;
    document.getElementById('editTelefono').value = telefono;
    document.getElementById('editEmail').value = email;

    var modal = new bootstrap.Modal(document.getElementById('modalEditar'));
    modal.show();
}

// SweetAlert2 eliminar
function confirmarEliminacion(idPaciente) {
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
            window.location.href = 'PacienteServlet?accion=eliminar&idPaciente=' + idPaciente;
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
