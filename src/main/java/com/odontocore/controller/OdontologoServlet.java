package com.odontocore.controller;

import com.odontocore.dao.OdontologoDAOImpl;
import com.odontocore.interfaces.OdontologoDAO;
import com.odontocore.model.Odontologo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/OdontologoServlet")
public class OdontologoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private OdontologoDAO odontologoDAO;

    public OdontologoServlet() {
        super();
        odontologoDAO = new OdontologoDAOImpl();
    }

    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar"; // Por defecto listar
        }

        System.out.println("Accion recibida en OdontologoServlet: " + accion);

        switch (accion) {
            case "registrar":
                registrarOdontologo(request, response);
                break;
            case "actualizar":
                actualizarOdontologo(request, response);
                break;
            case "listar":
                listarOdontologos(request, response);
                break;
            default:
                listarOdontologos(request, response);
                break;
        }
    }

    private void registrarOdontologo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nombres = request.getParameter("nombres");
        String apellidos = request.getParameter("apellidos");
        String especialidad = request.getParameter("especialidad");
        boolean activo = request.getParameter("activo") != null;

        System.out.println("Datos recibidos para registrar:");
        System.out.println("Nombres: " + nombres);
        System.out.println("Apellidos: " + apellidos);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Activo: " + activo);

        Odontologo odontologo = new Odontologo();
        odontologo.setNombres(nombres);
        odontologo.setApellidos(apellidos);
        odontologo.setEspecialidad(especialidad);
        odontologo.setActivo(activo);

        int resultado = odontologoDAO.registrar(odontologo);
        System.out.println("Resultado de insertar odontólogo: " + resultado);

        listarOdontologos(request, response);
    }

    private void actualizarOdontologo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("idOdontologo"));
            String nombres = request.getParameter("nombres");
            String apellidos = request.getParameter("apellidos");
            String especialidad = request.getParameter("especialidad");
            boolean activo = request.getParameter("activo") != null;

            System.out.println("Datos recibidos para actualizar:");
            System.out.println("ID: " + id);
            System.out.println("Nombres: " + nombres);
            System.out.println("Apellidos: " + apellidos);
            System.out.println("Especialidad: " + especialidad);
            System.out.println("Activo: " + activo);

            Odontologo odontologo = new Odontologo();
            odontologo.setIdOdontologo(id);
            odontologo.setNombres(nombres);
            odontologo.setApellidos(apellidos);
            odontologo.setEspecialidad(especialidad);
            odontologo.setActivo(activo);

            int resultado = odontologoDAO.actualizar(odontologo);
            System.out.println("Resultado de actualizar odontólogo: " + resultado);

        } catch (NumberFormatException e) {
            System.err.println("Error: ID de odontólogo inválido.");
        }
        listarOdontologos(request, response);
    }

    private void listarOdontologos(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Odontologo> lista = odontologoDAO.listarTodos();
        request.setAttribute("listaOdontologos", lista);
        request.getRequestDispatcher("Vistas/admin/gestionarOdontologos.jsp").forward(request, response);
    }
}
