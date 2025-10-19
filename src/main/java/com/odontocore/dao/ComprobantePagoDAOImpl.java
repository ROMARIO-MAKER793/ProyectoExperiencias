package com.odontocore.dao;

import com.odontocore.interfaces.ComprobantePagoDAO;
import com.odontocore.model.ComprobantePago;
import com.odontocore.util.MySqlConexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.Date; 

public class ComprobantePagoDAOImpl implements ComprobantePagoDAO {

    @Override
    public int registrar(ComprobantePago comprobante) {
        int resultado = 0;
        Connection cn = null;
        PreparedStatement pstm = null;
        String sql = "INSERT INTO ComprobantePago (fechaEmision, montoTotal, tipoComprobante, idCita) VALUES (?, ?, ?, ?)";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);

            
            pstm.setDate(1, new Date(comprobante.getFechaEmision().getTime()));
            pstm.setDouble(2, comprobante.getMontoTotal());
            pstm.setString(3, comprobante.getTipoComprobante()); 
            pstm.setInt(4, comprobante.getIdCita());

            resultado = pstm.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al registrar comprobante: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, null);
        }
        return resultado;
    }

    @Override
    public ComprobantePago buscarPorId(int idComprobante) {
        ComprobantePago compEncontrado = null;
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM ComprobantePago WHERE idComprobante = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setInt(1, idComprobante);
            rs = pstm.executeQuery();

            if (rs.next()) {
                compEncontrado = mapResultSetToComprobante(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar comprobante por ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, rs);
        }
        return compEncontrado;
    }

    @Override
    public List<ComprobantePago> buscarPorCita(int idCita) {
        List<ComprobantePago> listaComprobantes = new ArrayList<>();
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM ComprobantePago WHERE idCita = ? ORDER BY fechaEmision DESC";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setInt(1, idCita);
            rs = pstm.executeQuery();

            while (rs.next()) {
                listaComprobantes.add(mapResultSetToComprobante(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar comprobantes por Cita ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, rs);
        }
        return listaComprobantes;
    }

    @Override
    public List<ComprobantePago> listar() {
        List<ComprobantePago> listaComprobantes = new ArrayList<>();
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM ComprobantePago ORDER BY fechaEmision DESC";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            rs = pstm.executeQuery();

            while (rs.next()) {
                listaComprobantes.add(mapResultSetToComprobante(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar comprobantes: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, rs);
        }
        return listaComprobantes;
    }

    //metodos ayuda
    private ComprobantePago mapResultSetToComprobante(ResultSet rs) throws SQLException {
        ComprobantePago comp = new ComprobantePago();
        comp.setIdComprobante(rs.getInt("idComprobante"));
        comp.setFechaEmision(rs.getDate("fechaEmision"));
        comp.setMontoTotal(rs.getDouble("montoTotal"));
        comp.setTipoComprobante(rs.getString("tipoComprobante"));
        comp.setIdCita(rs.getInt("idCita"));
        return comp;
    }

    private void cerrarRecursos(Connection cn, PreparedStatement ps, ResultSet rs) {
         try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (cn != null) MySqlConexion.cerrarConexion(cn);
        } catch (SQLException e) {
            System.err.println("Error al cerrar " + e.getMessage());
            e.printStackTrace();
        }
    }
}