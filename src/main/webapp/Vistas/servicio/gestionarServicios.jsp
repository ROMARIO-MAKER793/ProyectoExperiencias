<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.odontocore.model.Servicio" %>
<%@ page import="java.util.ArrayList" %>

<%
    List<Servicio> listaServicios = (List<Servicio>) request.getAttribute("listaServicios");
    if (listaServicios == null) {
        listaServicios = new ArrayList<>();
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestión de Servicios</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
</head>
<body class="bg-light">

<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h3>📋 Gestión de Servicios</h3>
        <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#modalServicio">➕ Nuevo Servicio</button>
    </div>

    <!-- Tabla -->
    <div class="card shadow-sm">
        <div class="card-body">
            <table class="table table-bordered table-hover text-center align-middle">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Nombre</th>
                        <th>Descripción</th>
                        <th>Precio (S/.)</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                <% for (Servicio s : listaServicios) { %>
                    <tr>
                        <td><%= s.getIdServicio() %></td>
                        <td><%= s.getNombreServicio() %></td>
                        <td><%= s.getDescripcion() %></td>
                        <td><%= s.getPrecio() %></td>
                        <td>
                            <button class="btn btn-warning btn-sm" 
                                onclick="editarServicio('<%= s.getIdServicio() %>', '<%= s.getNombreServicio() %>', '<%= s.getDescripcion() %>', '<%= s.getPrecio() %>')">✏️ Editar</button>
                            <button class="btn btn-danger btn-sm" 
                                onclick="eliminarServicio('<%= s.getIdServicio() %>')">🗑️ Eliminar</button>
                        </td>
                    </tr>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>
</div>

<!-- Modal Registrar/Editar -->
<div class="modal fade" id="modalServicio" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <form action="<%= request.getContextPath() %>/ServicioServlet" method="post">
                <div class="modal-header bg-primary text-white">
                    <h5 class="modal-title">Registrar Servicio</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <input type="hidden" name="accion" id="accion" value="registrar">
                    <input type="hidden" name="idServicio" id="idServicio">
                    
                    <div class="mb-3">
                        <label class="form-label">Nombre del servicio</label>
                        <input type="text" name="nombre" id="nombre" class="form-control" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Descripción</label>
                        <textarea name="descripcion" id="descripcion" class="form-control" required></textarea>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Precio (S/.)</label>
                        <input type="number" step="0.01" name="precio" id="precio" class="form-control" required>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="submit" class="btn btn-success">Guardar</button>
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                </div>
            </form>
        </div>
    </div>
</div>

<!-- Scripts -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script>
    function editarServicio(id, nombre, descripcion, precio) {
        document.querySelector('.modal-title').textContent = "Editar Servicio";
        document.getElementById('accion').value = 'actualizar';
        document.getElementById('idServicio').value = id;
        document.getElementById('nombre').value = nombre;
        document.getElementById('descripcion').value = descripcion;
        document.getElementById('precio').value = precio;

        const modal = new bootstrap.Modal(document.getElementById('modalServicio'));
        modal.show();
    }

    function eliminarServicio(id) {
        Swal.fire({
            title: '¿Estás seguro?',
            text: "Esta acción eliminará el servicio permanentemente.",
            icon: 'warning',
            showCancelButton: true,
            confirmButtonText: 'Sí, eliminar',
            cancelButtonText: 'Cancelar'
        }).then((result) => {
            if (result.isConfirmed) {
                window.location.href = '<%= request.getContextPath() %>/ServicioServlet?accion=eliminar&idServicio=' + id;
            }
        });
    }

    <%-- Mostrar alertas de éxito o error --%>
    <% if (request.getParameter("msg") != null) { %>
        Swal.fire({
            icon: '<%= request.getParameter("tipo") %>',
            title: '<%= request.getParameter("msg") %>',
            showConfirmButton: false,
            timer: 2000
        });
    <% } %>
</script>

</body>
</html>
