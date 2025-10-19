package com.odontocore.controller;

import com.odontocore.dao.PacienteDAOImpl;
import com.odontocore.interfaces.PacienteDAO;
import com.odontocore.model.Paciente;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

 import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Servlet implementation class PacienteServlet
 */
	@WebServlet("/PacienteServlet")
	public class PacienteServlet extends HttpServlet {
	    private static final long serialVersionUID = 1L;

	    private PacienteDAO pacienteDAO;

	    public PacienteServlet() {
	        super();
	        this.pacienteDAO = new PacienteDAOImpl();
	    }

	    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    
	    	//HttpSession session = request.getSession(false);
	    	//if (session == null || session.getAttribute("usuarioLogueado") == null) {
	    	  //  response.sendRedirect(request.getContextPath() + "/Vistas/login.jsp");
	    	 //   return;
	    	//}
	    	
	    	

	        String accion = request.getParameter("accion"); 
	        if (accion == null) {
	            accion = "listar"; //mostrar la lista por defecto
	        }

	        switch (accion) {
	            case "listar":
	                listarPacientes(request, response);
	                break;
	            case "registrar":
	                registrarPaciente(request, response);
	                break;
	            case "mostrarEditar": // Acción para cargar datos en el formulario de edición
	                mostrarFormularioEditar(request, response);
	                break;
	            case "actualizar":
	                actualizarPaciente(request, response);
	                break;
	            case "eliminar":
	                eliminarPaciente(request, response);
	                break;
	            default:
	                listarPacientes(request, response);
	        }
	    }

	    private void listarPacientes(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	        List<Paciente> lista = pacienteDAO.listar();
	        request.setAttribute("listaPacientes", lista);
	        request.getRequestDispatcher("Vistas/admin/gestionarPacientes.jsp").forward(request, response);
	        System.out.println("Cantidad de pacientes encontrados: " + lista.size()); // <<-- debug
	    }
	    

	    private void registrarPaciente(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	        // 1. Obtener datos del formulario
	    	String dni = request.getParameter("dni");
	    	String nombres = request.getParameter("nombres");
	    	String apellidos = request.getParameter("apellidos");
	    	String telefono = request.getParameter("telefono");
	    	String email = request.getParameter("email");
	     

	        //crear objeto Paciente
	        Paciente nuevoPaciente = new Paciente();
	        nuevoPaciente.setDni(dni);
	        nuevoPaciente.setNombres(nombres);
	        nuevoPaciente.setApellidos(apellidos);
	        nuevoPaciente.setTelefono(telefono);
	        nuevoPaciente.setEmail(email);

	        //Registrar usando el DAO
	        int resultado = pacienteDAO.registrar(nuevoPaciente);

	        // Preparar mensaje y volver a listar
	        if (resultado > 0) {
	            request.setAttribute("mensajeExito", "Paciente registrado correctamente.");
	        } else {
	            request.setAttribute("mensajeError", "Error al registrar el paciente.");
	        }
	        listarPacientes(request, response); //Reenvía a la lista
	    }

	    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	        try {
	            int id = Integer.parseInt(request.getParameter("idPaciente"));
	            Paciente pacienteEditar = pacienteDAO.buscarPorId(id);

	            if (pacienteEditar != null) {
	                request.setAttribute("pacienteEditar", pacienteEditar);
	            } else {
	                request.setAttribute("mensajeError", "No se encontró el paciente a editar.");
	            }
	        } catch (NumberFormatException e) {
	            request.setAttribute("mensajeError", "ID de paciente inválido.");
	        }
	        // Siempre se vuelve a cargar la lista, incluso si hay error o se va a editar
	        listarPacientes(request, response);
	    }


	    private void actualizarPaciente(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	        try {
	            //obtener datos del formulario de edición
	            int id = Integer.parseInt(request.getParameter("idPaciente")); // ID oculto en el form
	            String dni = request.getParameter("dni");
		    	String nombres = request.getParameter("nombres");
		    	String apellidos = request.getParameter("apellidos");
		    	String telefono = request.getParameter("telefono");
		    	String email = request.getParameter("email");
		     
	            // 2. Crear objeto Paciente con los datos actualizados
	            Paciente pacienteActualizado = new Paciente();
	            pacienteActualizado.setIdPaciente(id);
	            pacienteActualizado.setDni(dni);
	            pacienteActualizado.setNombres(nombres);
	            pacienteActualizado.setApellidos(apellidos);
	            pacienteActualizado.setTelefono(telefono);
	            pacienteActualizado.setEmail(email);

	            // actualizar usando el DAO
	            int resultado = pacienteDAO.actualizar(pacienteActualizado);

	            //preparar mensaje
	            if (resultado > 0) {
	                request.setAttribute("mensajeExito", "Paciente actualizado correctamente.");
	            } else {
	                request.setAttribute("mensajeError", "Error al actualizar el paciente.");
	            }
	        } catch(NumberFormatException e) {
	             request.setAttribute("mensajeError", "ID de paciente inválido para actualizar.");
	        }
	        //volver a listar
	        listarPacientes(request, response);
	    }

	    private void eliminarPaciente(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	         try {
	            int id = Integer.parseInt(request.getParameter("idPaciente"));

	            // 1. Eliminar usando el DAO
	            int resultado = pacienteDAO.eliminar(id);

	            // 2. Preparar mensaje
	            if (resultado > 0) {
	                request.setAttribute("mensajeExito", "Paciente eliminado correctamente.");
	            } else {
	                request.setAttribute("mensajeError", "Error al eliminar el paciente (puede tener citas asociadas).");
	            }
	         } catch(NumberFormatException e) {
	              request.setAttribute("mensajeError", "ID de paciente inválido para eliminar.");
	         }
	        //Volver a listar
	        listarPacientes(request, response);
	    }
	
}
