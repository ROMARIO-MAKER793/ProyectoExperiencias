package com.odontocore.controller;

import com.odontocore.dao.ServicioDAOImpl;
import com.odontocore.interfaces.ServicioDAO;
import com.odontocore.model.Servicio;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/ServicioServlet")
public class ServicioServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ServicioDAO servicioDAO;

    public ServicioServlet() {
        super();
        this.servicioDAO = new ServicioDAOImpl();
    }

    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
      
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuarioLogueado") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        

        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar"; //lista or defecto
        }

        switch (accion) {
            case "listar":
                listarServicios(request, response);
                break;
            case "registrar":
                registrarServicio(request, response);
                break;
            case "mostrarEditar":
                mostrarFormularioEditar(request, response);
                break;
            case "actualizar":
                actualizarServicio(request, response);
                break;
            case "eliminar":
                eliminarServicio(request, response);
                break;
            default:
                listarServicios(request, response);
        }
    }

    private void listarServicios(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Servicio> lista = servicioDAO.listar();
        request.setAttribute("listaServicios", lista);
        request.getRequestDispatcher("Vistas/servicio/gestionarServicios.jsp").forward(request, response);
    }

    private void registrarServicio(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String nombre = request.getParameter("txtNombreServicio");
            String descripcion = request.getParameter("txtDescripcion");
            double precio = Double.parseDouble(request.getParameter("txtPrecio"));

            Servicio nuevoServicio = new Servicio();
            nuevoServicio.setNombreServicio(nombre);
            nuevoServicio.setDescripcion(descripcion);
            nuevoServicio.setPrecio(precio);

            int resultado = servicioDAO.registrar(nuevoServicio);

            if (resultado > 0) {
                request.setAttribute("mensajeExito", "Servicio registrado correctamente.");
            } else {
                request.setAttribute("mensajeError", "Error al registrar el servicio.");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("mensajeError", "Error: El precio debe ser un número válido.");
            e.printStackTrace();
        } catch (Exception e) {
             request.setAttribute("mensajeError", "Ocurrió un error inesperado al registrar.");
             e.printStackTrace();
        }
        listarServicios(request, response);
    }

    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("idServicio"));
            Servicio servicioEditar = servicioDAO.buscarPorId(id);

            if (servicioEditar != null) {
                request.setAttribute("servicioEditar", servicioEditar);
            } else {
                request.setAttribute("mensajeError", "No se encontró el servicio a editar.");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("mensajeError", "ID de servicio inválido.");
        }
        listarServicios(request, response);
    }

    private void actualizarServicio(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("txtIdServicioEdit"));
            String nombre = request.getParameter("txtNombreServicioEdit");
            String descripcion = request.getParameter("txtDescripcionEdit");
            double precio = Double.parseDouble(request.getParameter("txtPrecioEdit"));

            Servicio servicioActualizado = new Servicio();
            servicioActualizado.setIdServicio(id);
            servicioActualizado.setNombreServicio(nombre);
            servicioActualizado.setDescripcion(descripcion);
            servicioActualizado.setPrecio(precio);

            int resultado = servicioDAO.actualizar(servicioActualizado);

            if (resultado > 0) {
                request.setAttribute("mensajeExito", "Servicio actualizado correctamente.");
            } else {
                request.setAttribute("mensajeError", "Error al actualizar el servicio.");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("mensajeError", "Error: ID o Precio inválido para actualizar.");
            e.printStackTrace();
        } catch (Exception e) {
             request.setAttribute("mensajeError", "Ocurrió un error inesperado al actualizar.");
             e.printStackTrace();
        }
        listarServicios(request, response);
    }

    private void eliminarServicio(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("idServicio"));
            int resultado = servicioDAO.eliminar(id);

            if (resultado > 0) {
                request.setAttribute("mensajeExito", "Servicio eliminado correctamente.");
            } else {
                
                request.setAttribute("mensajeError", "Error al eliminar el servicio (puede estar asociado a citas existentes).");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("mensajeError", "ID de servicio inválido para eliminar.");
        } catch (Exception e) { 
             request.setAttribute("mensajeError", "Error al eliminar el servicio (puede estar asociado a citas existentes).");
             e.printStackTrace();
        }
        listarServicios(request, response);
    }
}