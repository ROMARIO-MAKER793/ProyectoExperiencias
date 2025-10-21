package com.odontocore.controller;

import com.odontocore.dao.UsuarioDAOImpl;
import com.odontocore.interfaces.UsuarioDAO;
import com.odontocore.model.Usuario;
import com.odontocore.model.Odontologo;
import com.odontocore.model.Paciente;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import java.util.List;

@WebServlet("/UsuarioServlet")
public class UsuarioServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private UsuarioDAO usuarioDAO;

    public UsuarioServlet() {
        super();
        this.usuarioDAO = new UsuarioDAOImpl();
    }

    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accion = request.getParameter("accion");
        System.out.println("Acción recibida: " + request.getParameter("accion"));
        System.out.println("Context Path: " + request.getContextPath());

        if (accion == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        switch (accion) {
            case "login":
                validarLogin(request, response);
                break;
            case "logout":
                cerrarSesion(request, response);
                break;
            case "registrar": // <-- Nuevo caso
                registrarUsuario(request, response);
                break;
            case "listar" :
            	listarUsuarios(request , response);
            	break;
            case "actualizar" :
            	editarUsuario(request , response);
            	break;
            	
            case "eliminar" :
            	eliminarUsuario(request , response);
            	break;
            default:
                 response.sendRedirect("login.jsp");
        }
    }


	private void validarLogin(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nombreUsuario = request.getParameter("txtUsuario");
        String contrasena = request.getParameter("txtPassword");

        Usuario usuarioValidado = usuarioDAO.validarUsuario(nombreUsuario, contrasena);

        if (usuarioValidado != null) {
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogueado", usuarioValidado);
            session.setAttribute("rolUsuario", usuarioValidado.getRol());
            response.sendRedirect("Vistas/admin/panelAdmin.jsp?loginExitoso=true");
        } else {
            request.setAttribute("mensajeError", "Usuario o contraseña incorrectos.");
            request.getRequestDispatcher("Vistas/login.jsp").forward(request, response);
        }
    }

    private void cerrarSesion(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        response.sendRedirect(request.getContextPath() + "/Vistas/index.jsp");

    }

    //metodo para registrar
    

    private void registrarUsuario(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //Obtener datos del formulario de registro
    	String nombreUsuario = request.getParameter("nombreUsuario");
    	String contrasena = request.getParameter("password");
    	String rol = request.getParameter("rol");
    	String idOdontologoStr = request.getParameter("idOdontologo");

       
        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombreUsuario(nombreUsuario);
        nuevoUsuario.setPassword(contrasena); // El DAO se encargará de hashear
        nuevoUsuario.setRol(rol);
        try {
            //manejar la conversión de idOdontologo (si viene y no es vacío)
            if (idOdontologoStr != null && !idOdontologoStr.isEmpty()) {
                nuevoUsuario.setIdOdontologo(Integer.parseInt(idOdontologoStr));
            } else {
                nuevoUsuario.setIdOdontologo(null); // O manejar como nulo si la BD lo permite
            }
        } catch (NumberFormatException e) {
             System.err.println("Error al convertir idOdontologo: " + e.getMessage());
             //mensaje de error
             request.setAttribute("mensajeError", "ID de Odontólogo inválido.");
            
             request.getRequestDispatcher("Vistas/admin/gestionarUsuarios.jsp").forward(request, response);
             return;//sale si hay error
        }


        //llamar al DAO para registrar
        int resultado = usuarioDAO.registrar(nuevoUsuario);

        if (resultado > 0) {
            request.setAttribute("mensajeExito", "Usuario registrado correctamente.");
        } else {
            request.setAttribute("mensajeError", "Error al registrar el usuario. Verifique los datos.");
        }
        listarUsuarios(request, response);
        System.out.println("Accion recibida: " + request.getParameter("accion"));
        System.out.println("Datos recibidos: " + nombreUsuario + ", " + contrasena + ", " + rol + ", " + idOdontologoStr);
        System.out.println("Resultado de insertar: " + resultado);
    }

    
     private void listarUsuarios(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
      
    	 List<Usuario> lista = usuarioDAO.listar();
	        request.setAttribute("listaUsuarios", lista);
	        request.getRequestDispatcher("Vistas/admin/gestionarUsuarios.jsp").forward(request, response);
        
     }
     
     private void editarUsuario(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	    try {
    	        int idUsuario = Integer.parseInt(request.getParameter("idUsuario"));
    	        String nombreUsuario = request.getParameter("nombreUsuario");
    	        String contrasena = request.getParameter("password");
    	        String rol = request.getParameter("rol");
    	        String idOdontologoStr = request.getParameter("idOdontologo");

    	        Usuario usuario = new Usuario();
    	        usuario.setIdUsuario(idUsuario);
    	        usuario.setNombreUsuario(nombreUsuario);

    	        // Solo actualizar la contraseña si se ingresó algo
    	        if (contrasena != null && !contrasena.isEmpty()) {
    	            usuario.setPassword(contrasena);
    	        }

    	        usuario.setRol(rol);

    	        if (idOdontologoStr != null && !idOdontologoStr.isEmpty()) {
    	            usuario.setIdOdontologo(Integer.parseInt(idOdontologoStr));
    	        } else {
    	            usuario.setIdOdontologo(null); // nulo si no hay odontólogo
    	        }
    	        int resultado = usuarioDAO.actualizar(usuario); // tu método DAO para actualizar

    	        if (resultado > 0) {
    	            request.setAttribute("mensajeExito", "Usuario actualizado correctamente.");
    	        } else {
    	            request.setAttribute("mensajeError", "Error al actualizar el usuario. Verifique los datos.");
    	        }

    	        // Volvemos a listar los usuarios
    	        listarUsuarios(request, response);

    	    } catch (NumberFormatException e) {
    	        request.setAttribute("mensajeError", "ID de usuario u odontólogo inválido.");
    	        listarUsuarios(request, response);
    	    }
    	}
     
     
     private void eliminarUsuario(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
         try {
             int id = Integer.parseInt(request.getParameter("id"));
             int resultado = usuarioDAO.eliminar(id);

             if (resultado > 0) request.setAttribute("mensajeExito", "Usuario eliminado correctamente.");
             else request.setAttribute("mensajeError", "Error al eliminar el usuario.");
         } catch (NumberFormatException e) {
             request.setAttribute("mensajeError", "ID de usuario inválido.");
         }

         listarUsuarios(request, response);
     }


//faltan mas metodos
}