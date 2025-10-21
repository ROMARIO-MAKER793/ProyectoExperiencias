package com.odontocore.controller;

import com.odontocore.interfaces.CitaDAO;
import com.odontocore.interfaces.OdontologoDAO;
import com.odontocore.interfaces.PacienteDAO;
import com.odontocore.interfaces.ServicioDAO;
import com.odontocore.dao.CitaDAOImpl;
import com.odontocore.dao.OdontologoDAOImpl;
import com.odontocore.dao.PacienteDAOImpl;
import com.odontocore.dao.ServicioDAOImpl;
import com.odontocore.model.Cita;
import com.odontocore.model.Paciente;
import com.odontocore.model.Servicio;
import com.odontocore.model.Odontologo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/CitaServlet")
public class CitaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private CitaDAO citaDAO = new CitaDAOImpl();
    private PacienteDAO pacienteDAO = new PacienteDAOImpl();
    private OdontologoDAO odontologoDAO = new OdontologoDAOImpl();
    private ServicioDAO servicioDAO = new ServicioDAOImpl(); 
    
    public CitaServlet() {
        super();
        this.citaDAO = new CitaDAOImpl();
        this.pacienteDAO = new PacienteDAOImpl();
        this.odontologoDAO = new OdontologoDAOImpl();
    }

    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "verPortal":
                mostrarPortal(request, response);
                break;
            case "solicitar":
                solicitarCita(request, response);
                break;
            case "listar":
                listarTodasCitas(request, response);
                break;
            case "editar":
                cargarCitaEditar(request, response);
                break;

                
            case "actualizar":
                actualizarCita(request, response);
                request.setAttribute("mensajeExito", "La cita se actualizó correctamente ✅");
                break;

            case "confirmar":
                confirmarCita(request, response);
                break;
            case "cancelar":
                cancelarCita(request, response);
                break;
            case "registrarManual":
                mostrarFormularioCita(request, response);
                break;
            case "guardarCitaManual":
                registrarCitaManual(request, response);
                break;
            default:
                listarTodasCitas(request, response);
                break;
        }
    }

    // ===================== MÉTODOS PARA PACIENTES =====================

    private void mostrarPortal(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Servicio> servicios = new ServicioDAOImpl().listar();
        request.setAttribute("servicios", servicios);
        request.getRequestDispatcher("portalServicios.jsp").forward(request, response);
    }

    private void solicitarCita(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String dniPaciente = request.getParameter("txtDni");
            String nombresPaciente = request.getParameter("txtNombres");
            String apellidosPaciente = request.getParameter("txtApellidos");
            String emailPaciente = request.getParameter("txtEmail");
            String telefonoPaciente = request.getParameter("txtTelefono");
            String fechaHoraStr = request.getParameter("txtFechaHora");
            int idOdontologo = Integer.parseInt(request.getParameter("cmbOdontologo"));
            int idServicio = Integer.parseInt(request.getParameter("cmbServicio"));

            Paciente paciente = pacienteDAO.buscarPorDni(dniPaciente);
            if (paciente == null) {
                paciente = new Paciente();
                paciente.setDni(dniPaciente);
                paciente.setNombres(nombresPaciente);
                paciente.setApellidos(apellidosPaciente);
                paciente.setEmail(emailPaciente);
                paciente.setTelefono(telefonoPaciente);
                pacienteDAO.registrar(paciente);
                paciente = pacienteDAO.buscarPorDni(dniPaciente);
            }

            Cita nuevaCita = new Cita();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
            Date fechaHora = sdf.parse(fechaHoraStr);

            nuevaCita.setFechaHora(fechaHora);
            nuevaCita.setEstadoCita("Solicitada");
            nuevaCita.setIdPaciente(paciente.getIdPaciente());
            nuevaCita.setIdOdontologo(idOdontologo);
            nuevaCita.setServicio(new ServicioDAOImpl().buscarPorId(idServicio));

            int resultado = citaDAO.registrar(nuevaCita);

            if (resultado > 0) {
                request.setAttribute("mensajeExito", "Su solicitud de cita ha sido enviada.");
            } else {
                request.setAttribute("mensajeError", "No se pudo registrar su solicitud.");
            }
            request.getRequestDispatcher("portalConfirmacion.jsp").forward(request, response);

        } catch (ParseException e) {
            request.setAttribute("mensajeError", "Formato de fecha/hora incorrecto.");
            e.printStackTrace();
            request.getRequestDispatcher("portalServicios.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            request.setAttribute("mensajeError", "Error con datos numéricos.");
            e.printStackTrace();
            request.getRequestDispatcher("portalServicios.jsp").forward(request, response);
        }
    }

    // ===================== MÉTODOS PARA PERSONAL =====================

    private void listarTodasCitas(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Cita> lista = citaDAO.listarTodas();
        System.out.println("📋 Entrando a listarTodasCitas()...");
        System.out.println("🧾 Total citas encontradas: " + (lista != null ? lista.size() : 0));
        for (Cita c : lista) {
            System.out.println("➡️ Cita ID: " + c.getIdCita() + 
                               " | Paciente ID: " + c.getIdPaciente() + 
                               " | Odontólogo ID: " + c.getIdOdontologo() + 
                               " | Estado: " + c.getEstadoCita());
        }

        List<Servicio> listaServicios = new ServicioDAOImpl().listar();
        List<Odontologo> listaOdontologos = odontologoDAO.listarTodos();
        List<Paciente> listaPacientes = pacienteDAO.listar();

        request.setAttribute("listaCitas", lista);
        request.setAttribute("listaServicios", listaServicios);
        request.setAttribute("listaOdontologos", listaOdontologos);
        request.setAttribute("listaPacientes", listaPacientes);

        request.getRequestDispatcher("Vistas/admin/gestionarCita.jsp").forward(request, response);
    }


    private void confirmarCita(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int idCita = Integer.parseInt(request.getParameter("idCita"));
            int resultado = citaDAO.actualizarEstado(idCita, "Confirmada");

            if (resultado > 0) {
                request.setAttribute("mensajeExito", "Cita confirmada correctamente.");
            } else {
                request.setAttribute("mensajeError", "No se pudo confirmar la cita.");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("mensajeError", "ID de cita inválido.");
            e.printStackTrace();
        }
        listarTodasCitas(request, response);
    }

    private void cancelarCita(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int idCita = Integer.parseInt(request.getParameter("idCita"));
            int resultado = citaDAO.actualizarEstado(idCita, "Cancelada");

            if (resultado > 0) {
                request.setAttribute("mensajeExito", "Cita cancelada correctamente.");
            } else {
                request.setAttribute("mensajeError", "No se pudo cancelar la cita.");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("mensajeError", "ID de cita inválido.");
            e.printStackTrace();
        }
        listarTodasCitas(request, response);
    }

    // ===================== NUEVO: FORMULARIO MANUAL =====================

    private void mostrarFormularioCita(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Cita> listaCitas = citaDAO.listarTodas();
        List<Servicio> listaServicios = new ServicioDAOImpl().listar();
        List<Odontologo> listaOdontologos = odontologoDAO.listarTodos();
        List<Paciente> listaPacientes = pacienteDAO.listar();

        request.setAttribute("listaCitas", listaCitas);
        request.setAttribute("listaServicios", listaServicios);
        request.setAttribute("listaOdontologos", listaOdontologos);
        request.setAttribute("listaPacientes", listaPacientes);
        request.setAttribute("abrirModal", true);

        request.getRequestDispatcher("Vistas/admin/gestionarCita.jsp").forward(request, response);
    }

    private void registrarCitaManual(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int idPaciente = Integer.parseInt(request.getParameter("cmbPaciente"));
            int idOdontologo = Integer.parseInt(request.getParameter("cmbOdontologo"));
            int idServicio = Integer.parseInt(request.getParameter("cmbServicio"));
            String fechaHoraStr = request.getParameter("txtFechaHora");
            String estado = request.getParameter("cmbEstado");
            
            System.out.println("🧩 Entrando a registrarCitaManual...");
            System.out.println("Paciente: " + idPaciente);
            System.out.println("Odontólogo: " + idOdontologo);
            System.out.println("Servicio: " + idServicio);
            System.out.println("Fecha y hora: " + fechaHoraStr);

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
            Date fechaHora = sdf.parse(fechaHoraStr);

            Cita nueva = new Cita();
            nueva.setFechaHora(fechaHora);
            nueva.setEstadoCita(estado);
            nueva.setIdPaciente(idPaciente);
            nueva.setIdOdontologo(idOdontologo);
            nueva.setServicio(new ServicioDAOImpl().buscarPorId(idServicio));
            nueva.setIdServicio(idServicio); 

            int resultado = citaDAO.registrar(nueva);

            if (resultado > 0) {
                System.out.println("✅ Cita registrada correctamente.");
                response.sendRedirect("CitaServlet?accion=listar");
            } else {
                System.out.println("❌ Error al registrar cita.");
                response.sendRedirect("CitaServlet?accion=listar&error=1");
            }


        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("mensajeError", "Error al registrar la cita: " + e.getMessage());
        }
        
        
       
        

    }
    
 // ===================== EDITAR / ACTUALIZAR CITA =====================

   

    private void actualizarCita(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	System.out.println("➡️ Entrando a actualizarCita...");
    	System.out.println("idCita = " + request.getParameter("idCita"));
    	System.out.println("cmbPaciente = " + request.getParameter("cmbPaciente"));
    	System.out.println("cmbOdontologo = " + request.getParameter("cmbOdontologo"));
    	System.out.println("cmbServicio = " + request.getParameter("cmbServicio"));
    	System.out.println("txtFechaHora = " + request.getParameter("txtFechaHora"));
    	System.out.println("cmbEstado = " + request.getParameter("cmbEstado"));

        try {
            int idCita = Integer.parseInt(request.getParameter("idCita"));
            int idPaciente = Integer.parseInt(request.getParameter("cmbPaciente"));
            int idOdontologo = Integer.parseInt(request.getParameter("cmbOdontologo"));
            int idServicio = Integer.parseInt(request.getParameter("cmbServicio"));
            String fechaHoraStr = request.getParameter("txtFechaHora");
            String estado = request.getParameter("cmbEstado");

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
            Date fechaHora = sdf.parse(fechaHoraStr);

            Cita cita = new Cita();
            cita.setIdCita(idCita);
            cita.setFechaHora(fechaHora);
            cita.setEstadoCita(estado);
            cita.setIdPaciente(idPaciente);
            cita.setIdOdontologo(idOdontologo);
            cita.setServicio(new ServicioDAOImpl().buscarPorId(idServicio));

            int resultado = citaDAO.actualizar(cita);

            if (resultado > 0) {
                request.setAttribute("mensajeExito", "Cita actualizada correctamente.");
            } else {
                request.setAttribute("mensajeError", "No se pudo actualizar la cita.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("mensajeError", "Error al actualizar la cita: " + e.getMessage());
        }

        listarTodasCitas(request, response);
    }
    
    private void cargarCitaEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	 try {
    	        int idCita = Integer.parseInt(request.getParameter("idCita"));
    	        Cita citaEditar = citaDAO.buscarPorId(idCita);

    	        // 🟩 Esta línea carga la lista completa de citas
    	        request.setAttribute("listaCitas", citaDAO.listarTodas());

    	        // 🟩 También cargamos las listas de apoyo para los combos
    	        request.setAttribute("listaPacientes", pacienteDAO.listar());
    	        request.setAttribute("listaOdontologos", odontologoDAO.listarTodos());
    	        request.setAttribute("listaServicios", servicioDAO.listar());

    	        // 🟩 Enviamos la cita seleccionada para el modal
    	        request.setAttribute("citaEditar", citaEditar);

    	        // 🟩 Volvemos al mismo JSP
    	        request.getRequestDispatcher("Vistas/admin/gestionarCita.jsp").forward(request, response);

    	    } catch (Exception e) {
    	        e.printStackTrace();
    	        request.setAttribute("mensajeError", "No se pudo cargar la cita: " + e.getMessage());
    	        listarTodasCitas(request, response);
    	    }

    }
}
