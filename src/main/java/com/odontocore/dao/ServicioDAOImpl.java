package com.odontocore.dao;

import com.odontocore.interfaces.ServicioDAO;
import com.odontocore.model.Servicio;
import com.odontocore.util.MySqlConexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ServicioDAOImpl implements ServicioDAO {

    @Override
    public int registrar(Servicio servicio) {
        int resultado = 0;
        Connection cn = null;
        PreparedStatement pstm = null;
        String sql = "INSERT INTO Servicio (nombreServicio, descripcion, precio) VALUES (?, ?, ?)";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setString(1, servicio.getNombreServicio());
            pstm.setString(2, servicio.getDescripcion());
            pstm.setDouble(3, servicio.getPrecio());

            resultado = pstm.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al registrar servicio: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (pstm != null) pstm.close();
                if (cn != null) MySqlConexion.cerrarConexion(cn);
            } catch (SQLException e2) {
                e2.printStackTrace();
            }
        }
        return resultado;
    }

    @Override
    public int actualizar(Servicio servicio) {
        int resultado = 0;
        Connection cn = null;
        PreparedStatement pstm = null;
        String sql = "UPDATE Servicio SET nombreServicio = ?, descripcion = ?, precio = ? WHERE idServicio = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setString(1, servicio.getNombreServicio());
            pstm.setString(2, servicio.getDescripcion());
            pstm.setDouble(3, servicio.getPrecio());
            pstm.setInt(4, servicio.getIdServicio());

            resultado = pstm.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al actualizar servicio: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (pstm != null) pstm.close();
                if (cn != null) MySqlConexion.cerrarConexion(cn);
            } catch (SQLException e2) {
                e2.printStackTrace();
            }
        }
        return resultado;
    }

    @Override
    public int eliminar(int idServicio) {
        int resultado = 0;
        Connection cn = null;
        PreparedStatement pstm = null;
        String sql = "DELETE FROM Servicio WHERE idServicio = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setInt(1, idServicio);

            resultado = pstm.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al eliminar servicio: " + e.getMessage());
            //hayq que considerar el impacto si este servicio está asociado a citas existentes(una llave foranea)
            e.printStackTrace();
        } finally {
            try {
                if (pstm != null) pstm.close();
                if (cn != null) MySqlConexion.cerrarConexion(cn);
            } catch (SQLException e2) {
                e2.printStackTrace();
            }
        }
        return resultado;
    }

    @Override
    public Servicio buscarPorId(int idServicio) {
        Servicio servicioEncontrado = null;
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM Servicio WHERE idServicio = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setInt(1, idServicio);
            rs = pstm.executeQuery();

            if (rs.next()) {
                servicioEncontrado = new Servicio();
                servicioEncontrado.setIdServicio(rs.getInt("idServicio"));
                servicioEncontrado.setNombreServicio(rs.getString("nombreServicio"));
                servicioEncontrado.setDescripcion(rs.getString("descripcion"));
                servicioEncontrado.setPrecio(rs.getDouble("precio"));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar servicio por ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstm != null) pstm.close();
                if (cn != null) MySqlConexion.cerrarConexion(cn);
            } catch (SQLException e2) {
                e2.printStackTrace();
            }
        }
        return servicioEncontrado;
    }

    @Override
    public List<Servicio> listar() {
        List<Servicio> listaServicios = new ArrayList<>();
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM Servicio ORDER BY nombreServicio";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            rs = pstm.executeQuery();

            while (rs.next()) {
                Servicio servicio = new Servicio();
                servicio.setIdServicio(rs.getInt("idServicio"));
                servicio.setNombreServicio(rs.getString("nombreServicio"));
                servicio.setDescripcion(rs.getString("descripcion"));
                servicio.setPrecio(rs.getDouble("precio"));
                listaServicios.add(servicio);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar servicios: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstm != null) pstm.close();
                if (cn != null) MySqlConexion.cerrarConexion(cn);
            } catch (SQLException e2) {
                e2.printStackTrace();
            }
        }
        return listaServicios;
    }
}