<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.odontocore.model.Cita , com.odontocore.model.Paciente , com.odontocore.model.Odontologo , com.odontocore.model.	Servicio" %>

<%
    List<Cita> listaCitas = (List<Cita>) request.getAttribute("listaCitas");
    if (listaCitas == null) {
        listaCitas = new ArrayList<>();
    }
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Gestión de Citas</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
</head>
<body class="bg-light">

<div class="container py-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="fw-bold text-primary">
            🦷 Gestión de Citas Odontológicas
        </h2>
        <a href="CitaServlet?accion=registrarManual" class="btn btn-success">
            ➕ Nueva Cita
        </a>
    </div>

 

    <!-- Tabla -->
    <div class="card shadow-sm">
        <div class="card-body">
            <table class="table table-hover align-middle">
                <thead class="table-primary">
                    <tr class="text-center">
                        <th>ID</th>
                        <th>Paciente</th>
                        <th>Odontólogo</th>
                        <th>Servicio</th>
                        <th>Fecha / Hora</th>
                        <th>Estado</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                <%
                    if (listaCitas.isEmpty()) {
                %>
                    <tr>
                        <td colspan="7" class="text-center text-muted py-4">
                            No hay citas registradas aún.
                        </td>
                    </tr>
                <%
                    } else {
                        for (Cita c : listaCitas) {
                %>
                    <tr class="text-center">
                        <td><%= c.getIdCita() %></td>
                        <td><%= c.getPaciente().getNombres() %> <%= c.getPaciente().getApellidos() %></td>
                        <td><%= c.getOdontologo().getNombres() %> <%= c.getOdontologo().getApellidos() %></td>
                        <td><%= c.getServicio().getNombreServicio() %></td>
                        <td><%= new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(c.getFechaHora()) %></td>
                        <td>
                            <span class="badge bg-<%= c.getEstadoCita().equalsIgnoreCase("Confirmada") ? "success" : c.getEstadoCita().equalsIgnoreCase("Cancelada") ? "danger" : "warning" %>">
                                <%= c.getEstadoCita() %>
                            </span>
                        </td>
                        <td>
                            <div class="d-flex justify-content-center gap-2">
                                <button class="btn btn-sm btn-info text-white"
                                        onclick="mostrarDetalle('<%= c.getPaciente().getNombres() %> <%= c.getPaciente().getApellidos() %>', '<%= c.getOdontologo().getNombres() %> <%= c.getOdontologo().getApellidos() %>', '<%= c.getServicio().getNombreServicio() %>', '<%= new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(c.getFechaHora()) %>', '<%= c.getEstadoCita() %>')">
                                    🔍 Ver
                                </button>
                                <a href="CitaServlet?accion=editar&idCita=<%= c.getIdCita() %>" class="btn btn-sm btn-primary">✏️ Editar</a>
                                <a href="CitaServlet?accion=generarPDF&idCita=<%= c.getIdCita() %>" 
								   	class="btn btn-sm btn-danger">
								   🧾 Descargar PDF
								</a>
                                <button class="btn btn-sm btn-danger" onclick="confirmarEliminacion(<%= c.getIdCita() %>)">🗑️ Eliminar</button>
                                <% if (!c.getEstadoCita().equalsIgnoreCase("Confirmada")) { %>
                                    <button class="btn btn-sm btn-success" onclick="cambiarEstado(<%= c.getIdCita() %>, 'confirmar')">✅ Confirmar</button>
                                <% } %>
                                <% if (!c.getEstadoCita().equalsIgnoreCase("Cancelada")) { %>
                                    <button class="btn btn-sm btn-secondary" onclick="cambiarEstado(<%= c.getIdCita() %>, 'cancelar')">🚫 Cancelar</button>
                                <% } %>
                            </div>
                        </td>
                    </tr>
                <%
                        }
                    }
                %>
                </tbody>
            </table>
        </div>
    </div>
</div>

<!-- Modal para registrar cita manual -->
<div class="modal fade" id="modalRegistrarCita" tabindex="-1">
  <div class="modal-dialog modal-lg modal-dialog-centered">
    <div class="modal-content">
      <div class="modal-header bg-success text-white">
        <h5 class="modal-title">Registrar Nueva Cita</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
      </div>
      <div class="modal-body">
        <form action="CitaServlet?accion=guardarCitaManual" method="post">
            <div class="mb-3">
                <label class="form-label">Paciente</label>
                <select class="form-select" name="cmbPaciente" required>
                    <option value="">Seleccione...</option>
                    <% for (Paciente p : (List<Paciente>)request.getAttribute("listaPacientes")) { %>
                        <option value="<%= p.getIdPaciente() %>"><%= p.getNombres() %> <%= p.getApellidos() %></option>
                    <% } %>
                </select>
            </div>
            <div class="mb-3">
                <label class="form-label">Odontólogo</label>
                <select class="form-select" name="cmbOdontologo" required>
                    <option value="">Seleccione...</option>
                    <% for (Odontologo o : (List<Odontologo>)request.getAttribute("listaOdontologos")) { %>
                        <option value="<%= o.getIdOdontologo() %>"><%= o.getNombres() %> <%= o.getApellidos() %></option>
                    <% } %>
                </select>
            </div>
            <div class="mb-3">
                <label class="form-label">Servicio</label>
                <select class="form-select" name="cmbServicio" required>
                    <option value="">Seleccione...</option>
                    <% for (Servicio s : (List<Servicio>)request.getAttribute("listaServicios")) { %>
                        <option value="<%= s.getIdServicio() %>"><%= s.getNombreServicio() %></option>
                    <% } %>
                </select>
            </div>
            <div class="mb-3">
                <label class="form-label">Fecha y Hora</label>
                <input type="datetime-local" class="form-control" name="txtFechaHora" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Estado</label>
                <select class="form-select" name="cmbEstado" required>
                    <option value="Solicitada">Solicitada</option>
                    <option value="Confirmada">Confirmada</option>
                    <option value="Cancelada">Cancelada</option>
                </select>
            </div>
            <div class="text-end">
                <button type="submit" class="btn btn-success">Guardar Cita</button>
            </div>
        </form>
      </div>
    </div>
  </div>
</div>

<!-- Modal Editar Cita -->
<div class="modal fade" id="modalEditarCita" tabindex="-1">
  <div class="modal-dialog modal-lg modal-dialog-centered">
    <div class="modal-content">
      <div class="modal-header bg-primary text-white">
        <h5 class="modal-title">✏️ Editar Cita</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
      </div>
      <div class="modal-body">
        <form action="CitaServlet?accion=actualizar" method="post">
            <input type="hidden" name="idCita" value="<%= request.getAttribute("citaEditar") != null ? ((Cita)request.getAttribute("citaEditar")).getIdCita() : "" %>">
            
            <!-- Paciente -->
            <div class="mb-3">
                <label class="form-label">Paciente</label>
                <select class="form-select" name="cmbPaciente" required>
                    <option value="">Seleccione...</option>
                    <% 
                        Cita cita = (Cita) request.getAttribute("citaEditar");
                        List<Paciente> listaPacientes = (List<Paciente>) request.getAttribute("listaPacientes");
                        for (Paciente p : listaPacientes) { 
                    %>
                        <option value="<%= p.getIdPaciente() %>" <%= cita != null && cita.getPaciente().getIdPaciente() == p.getIdPaciente() ? "selected" : "" %>>
                            <%= p.getNombres() %> <%= p.getApellidos() %>
                        </option>
                    <% } %>
                </select>
            </div>
            
            <!-- Odontólogo -->
            <div class="mb-3">
                <label class="form-label">Odontólogo</label>
                <select class="form-select" name="cmbOdontologo" required>
                    <option value="">Seleccione...</option>
                    <% 
                        List<Odontologo> listaOdontologos = (List<Odontologo>) request.getAttribute("listaOdontologos");
                        for (Odontologo o : listaOdontologos) { 
                    %>
                        <option value="<%= o.getIdOdontologo() %>" <%= cita != null && cita.getOdontologo().getIdOdontologo() == o.getIdOdontologo() ? "selected" : "" %>>
                            <%= o.getNombres() %> <%= o.getApellidos() %>
                        </option>
                    <% } %>
                </select>
            </div>

            <!-- Servicio -->
            <div class="mb-3">
                
                    <%
    List<Servicio> listaServicios = (List<Servicio>) request.getAttribute("listaServicios");
    Cita citaEncontrada = (Cita) request.getAttribute("citaEditar");
    Integer idServicioSeleccionado = (citaEncontrada != null && cita.getServicio() != null)
        ? cita.getServicio().getIdServicio()
        : null;
%>
</select>

	<select name="cmbServicio" class="form-select" required>
    <option value="">Seleccione un servicio</option>
    <% if (listaServicios != null) {
           for (Servicio s : listaServicios) { %>
        <option value="<%= s.getIdServicio() %>"
            <%= (idServicioSeleccionado != null && idServicioSeleccionado.equals(s.getIdServicio())) ? "selected" : "" %>>
            <%= s.getNombreServicio() %>
        </option>
    <%   }
       } %>
	</select>
            </div>

            <!-- Fecha/Hora -->
            <div class="mb-3">
                <label class="form-label">Fecha y Hora</label>
                <input type="datetime-local" class="form-control" name="txtFechaHora" required
                       value="<%= cita != null ? new java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm").format(cita.getFechaHora()) : "" %>">
            </div>

            <!-- Estado -->
            <div class="mb-3">
                <label class="form-label">Estado</label>
                <select class="form-select" name="cmbEstado" required>
                    <option value="Confirmada" <%= cita != null && cita.getEstadoCita().equals("Confirmada") ? "selected" : "" %>>Confirmada</option>
                    <option value="Cancelada" <%= cita != null && cita.getEstadoCita().equals("Cancelada") ? "selected" : "" %>>Cancelada</option>
                </select>
            </div>

            <div class="text-end">
                <button type="submit" class="btn btn-primary">Actualizar Cita</button>
            </div>
        </form>
      </div>
    </div>
  </div>
</div>


<!-- Modal Detalle -->
<div class="modal fade" id="detalleModal" tabindex="-1">
  <div class="modal-dialog modal-dialog-centered">
    <div class="modal-content">
      <div class="modal-header bg-primary text-white">
        <h5 class="modal-title">🦷 Detalle de Cita</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
      </div>
      <div class="modal-body">
        <p><strong>Paciente:</strong> <span id="detallePaciente"></span></p>
        <p><strong>Odontólogo:</strong> <span id="detalleOdontologo"></span></p>
        <p><strong>Servicio:</strong> <span id="detalleServicio"></span></p>
        <p><strong>Fecha y hora:</strong> <span id="detalleFecha"></span></p>
        <p><strong>Estado:</strong> <span id="detalleEstado"></span></p>
      </div>
    </div>
  </div>
</div>

<!-- Scripts -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<script>
function confirmarEliminacion(id) {
    Swal.fire({
        title: "¿Eliminar cita?",
        text: "Esta acción no se puede deshacer.",
        icon: "warning",
        showCancelButton: true,
        confirmButtonColor: "#d33",
        cancelButtonColor: "#3085d6",
        confirmButtonText: "Sí, eliminar",
        cancelButtonText: "Cancelar"
    }).then((result) => {
        if (result.isConfirmed) {
            window.location.href = "CitaServlet?accion=eliminar&idCita=" + id;
        }
    });
}

function cambiarEstado(id, accion) {
    let mensaje = accion === "confirmar" ? "¿Confirmar esta cita?" : "¿Cancelar esta cita?";
    let icono = accion === "confirmar" ? "success" : "question";
    Swal.fire({
        title: mensaje,
        icon: icono,
        showCancelButton: true,
        confirmButtonColor: "#3085d6",
        cancelButtonColor: "#aaa",
        confirmButtonText: "Sí, continuar",
        cancelButtonText: "No"
    }).then((result) => {
        if (result.isConfirmed) {
            window.location.href = "CitaServlet?accion=" + accion + "&idCita=" + id;
        }
    });
}

function mostrarDetalle(paciente, odontologo, servicio, fecha, estado) {
    document.getElementById("detallePaciente").innerText = paciente;
    document.getElementById("detalleOdontologo").innerText = odontologo;
    document.getElementById("detalleServicio").innerText = servicio;
    document.getElementById("detalleFecha").innerText = fecha;
    document.getElementById("detalleEstado").innerText = estado;
    new bootstrap.Modal(document.getElementById("detalleModal")).show();
}
</script>
<% if (request.getAttribute("abrirModal") != null) { %>
<script>
    document.addEventListener("DOMContentLoaded", function() {
        const modal = new bootstrap.Modal(document.getElementById("modalRegistrarCita"));
        modal.show();
    });
</script>
<% } %>

<script>
    <% if (request.getAttribute("citaEditar") != null) { %>
        const modalEditar = new bootstrap.Modal(document.getElementById('modalEditarCita'));
        modalEditar.show();
    <% } %>
</script>

<% if (request.getAttribute("mensajeExito") != null) { %>
<script>
Swal.fire({
    title: "¡Actualización exitosa!",
    text: "<%= request.getAttribute("mensajeExito") %>",
    icon: "success",
    confirmButtonColor: "#3085d6",
    confirmButtonText: "Aceptar"
});
</script>
<% } else if (request.getAttribute("mensajeError") != null) { %>
<script>
Swal.fire({
    title: "Error",
    text: "<%= request.getAttribute("mensajeError") %>",
    icon: "error",
    confirmButtonColor: "#d33",
    confirmButtonText: "Aceptar"
});
</script>
<% } %>


</body>
</html>
