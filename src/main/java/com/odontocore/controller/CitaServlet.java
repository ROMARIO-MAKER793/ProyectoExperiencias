package com.odontocore.controller;

import com.odontocore.interfaces.CitaDAO;
import com.odontocore.interfaces.OdontologoDAO;
import com.odontocore.interfaces.PacienteDAO;
import com.odontocore.dao.CitaDAOImpl;
import com.odontocore.dao.OdontologoDAOImpl;
import com.odontocore.dao.PacienteDAOImpl;
import com.odontocore.dao.ServicioDAOImpl;
import com.odontocore.model.Cita;
import com.odontocore.model.Paciente;
import com.odontocore.model.Servicio;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession; 

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/CitaServlet")
public class CitaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private CitaDAO citaDAO;
    private PacienteDAO pacienteDAO;
    private OdontologoDAO odontologoDAO;

    public CitaServlet() {
        super();
        this.citaDAO = new CitaDAOImpl();
        this.pacienteDAO = new PacienteDAOImpl();
        this.odontologoDAO = new OdontologoDAOImpl();
    }

    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accion = request.getParameter("accion");

  
        if (accion == null) {
            accion = "verPortal"; // por defecto muestra portal de servicios al paciente
        }

        switch (accion) {
            // acciones paciente
            case "verPortal":
                mostrarPortal(request, response);
                break;
            case "solicitar":
                solicitarCita(request, response);
                break;

            //acciones personal 
            case "verAgenda":
                verAgenda(request, response);
                break;
            case "confirmar":
                confirmarCita(request, response);
                break;
            case "cancelar":
                cancelarCita(request, response);
                break;
            case "registrarManual":
                 registrarCitaManual(request, response);
                 break;
            default:
                mostrarPortal(request, response);
        }
    }

    //metodos para el paciente

    private void mostrarPortal(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
       
        List<Servicio> servicios = new ServicioDAOImpl().listar();
        request.setAttribute("servicios", servicios);
        request.getRequestDispatcher("portalServicios.jsp").forward(request, response);
    }

    private void solicitarCita(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // 1. Obtener datos del formulario de solicitud
            String dniPaciente = request.getParameter("txtDni");
            String nombresPaciente = request.getParameter("txtNombres");
            String apellidosPaciente = request.getParameter("txtApellidos");
            String emailPaciente = request.getParameter("txtEmail");
            String telefonoPaciente = request.getParameter("txtTelefono");
            
            // puede ser que el formulario envíe la fecha y la hora
            String fechaHoraStr = request.getParameter("txtFechaHora"); 
            int idOdontologo = Integer.parseInt(request.getParameter("cmbOdontologo"));
            
            // bucar o registrar al paciente
            Paciente paciente = pacienteDAO.buscarPorDni(dniPaciente);
            if (paciente == null) {
                paciente = new Paciente();
                paciente.setDni(dniPaciente);
                paciente.setNombres(nombresPaciente);
                paciente.setApellidos(apellidosPaciente);
                paciente.setEmail(emailPaciente);
                paciente.setTelefono(telefonoPaciente);
                pacienteDAO.registrar(paciente);
                // vollvemos a buscarlo para obtener el ID generado
                paciente = pacienteDAO.buscarPorDni(dniPaciente);
            }

           
            Cita nuevaCita = new Cita();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date fechaHora = sdf.parse(fechaHoraStr);

            nuevaCita.setFechaHora(fechaHora);
            nuevaCita.setEstadoCita("Solicitada"); // Estado inicial
            nuevaCita.setIdPaciente(paciente.getIdPaciente());
            nuevaCita.setIdOdontologo(idOdontologo);
            
            
            int resultado = citaDAO.registrar(nuevaCita);

           
            if (resultado > 0) {
                 request.setAttribute("mensajeExito", "Su solicitud de cita ha sido enviada. Recibirá una confirmación por email.");
            } else {
                 request.setAttribute("mensajeError", "No se pudo registrar su solicitud. Intente nuevamente.");
            }
             request.getRequestDispatcher("portalConfirmacion.jsp").forward(request, response); // Una página simple de confirmación

        } catch (ParseException e) {
            request.setAttribute("mensajeError", "El formato de fecha u hora es incorrecto.");
            e.printStackTrace();
            request.getRequestDispatcher("portalServicios.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            request.setAttribute("mensajeError", "Hubo un error con los datos numéricos.");
            e.printStackTrace();
            request.getRequestDispatcher("portalServicios.jsp").forward(request, response);
        }
    }

    // metodos para el personal 

    private void verAgenda(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Lógica para mostrar la agenda. Podría filtrar por fecha.
        // por mientras listamos todas las citas solicitadas para que puedan ser gestionadas.
        List<Cita> citasSolicitadas = citaDAO.listarPorEstado("Solicitada");
        request.setAttribute("listaCitasSolicitadas", citasSolicitadas);
        
        // También podríamos cargar la lista de todas las citas del día
        List<Cita> citasDelDia = citaDAO.listarPorFecha(new Date()); // hoy
         request.setAttribute("listaCitasDelDia", citasDelDia);

        request.getRequestDispatcher("Vistas/cita/gestionarAgenda.jsp").forward(request, response);
    }
    
    private void confirmarCita(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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
        verAgenda(request, response); //cargar de nuevo vista de la agenda
    }

    private void cancelarCita(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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
        verAgenda(request, response);
    }
    
    private void registrarCitaManual(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
      
        System.out.println("REGISTRA CON LA MANO NO MAS HIJO MIO");
        verAgenda(request, response);
    }
}