package com.odontocore.controller;

import com.odontocore.interfaces.ComprobantePagoDAO;
import com.odontocore.interfaces.CitaDAO;
import com.odontocore.dao.ComprobantePagoDAOImpl;
import com.odontocore.dao.CitaDAOImpl;
import com.odontocore.model.ComprobantePago;
import com.odontocore.model.Cita;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Date;
import java.util.List;

@WebServlet("/ComprobantePagoServlet")
public class ComprobantePagoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ComprobantePagoDAO comprobanteDAO;
    private CitaDAO citaDAO; 

    public ComprobantePagoServlet() {
        super();
        this.comprobanteDAO = new ComprobantePagoDAOImpl();
        this.citaDAO = new CitaDAOImpl();
    }

    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuarioLogueado") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar"; //lista por defecto
        }

        switch (accion) {
            case "listar":
                listarComprobantes(request, response);
                break;
            case "mostrarRegistro": 
                mostrarFormularioRegistro(request, response);
                break;
            case "registrar":
                registrarComprobante(request, response);
                break;
            case "verDetalle":
                verDetalleComprobante(request, response);
                break;
            default:
                listarComprobantes(request, response);
        }
    }

    private void listarComprobantes(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<ComprobantePago> lista = comprobanteDAO.listar();
        request.setAttribute("listaComprobantes", lista);
        
        request.getRequestDispatcher("Vistas/admin/gestionarComprobantes.jsp").forward(request, response);
    }

    private void mostrarFormularioRegistro(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            //se necesita el id de la cita que se va a facturar
            int idCita = Integer.parseInt(request.getParameter("idCita"));
            Cita citaAFacturar = citaDAO.buscarPorId(idCita);

            if (citaAFacturar != null) {
                // mostrar detalles completos del objeto cita
                request.setAttribute("citaAFacturar", citaAFacturar);
                
            } else {
                request.setAttribute("mensajeError", "No se encontró la cita para generar el comprobante.");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("mensajeError", "ID de cita inválido.");
        }
        request.getRequestDispatcher("Vistas/pago/registrarComprobante.jsp").forward(request, response);
    }

    private void registrarComprobante(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int idCita = Integer.parseInt(request.getParameter("txtIdCita"));
            double montoTotal = Double.parseDouble(request.getParameter("txtMontoTotal"));
            String tipoComprobante = request.getParameter("cmbTipoComprobante");

            ComprobantePago nuevoComprobante = new ComprobantePago();
            nuevoComprobante.setFechaEmision(new Date()); 
            nuevoComprobante.setMontoTotal(montoTotal);

            nuevoComprobante.setTipoComprobante(tipoComprobante);
            nuevoComprobante.setIdCita(idCita);

            int resultado = comprobanteDAO.registrar(nuevoComprobante);

            if (resultado > 0) {
                request.setAttribute("mensajeExito", "Comprobante registrado correctamente.");
                
                citaDAO.actualizarEstado(idCita, "Completada");
            } else {
                request.setAttribute("mensajeError", "Error al registrar el comprobante.");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("mensajeError", "Error: ID de cita o Monto Total inválido.");
            e.printStackTrace();
        } catch (Exception e) {
            request.setAttribute("mensajeError", "Ocurrió un error inesperado.");
            e.printStackTrace();
        }
       //redirige a la lista general de comprobantes
        listarComprobantes(request, response);
    }

    private void verDetalleComprobante(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int idComprobante = Integer.parseInt(request.getParameter("idComprobante"));
            ComprobantePago comprobante = comprobanteDAO.buscarPorId(idComprobante);

            if (comprobante != null) {
                //para ver el detalle, también necesitamos los datos de la cita asociada
                Cita citaAsociada = citaDAO.buscarPorId(comprobante.getIdCita());
                request.setAttribute("comprobante", comprobante);
                request.setAttribute("citaAsociada", citaAsociada);
            } else {
                 request.setAttribute("mensajeError", "No se encontró el comprobante.");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("mensajeError", "ID de comprobante inválido.");
        }
        request.getRequestDispatcher("Vistas/pago/detalleComprobante.jsp").forward(request, response);
    }
}