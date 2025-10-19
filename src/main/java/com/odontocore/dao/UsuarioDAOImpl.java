package com.odontocore.dao;

import com.odontocore.interfaces.UsuarioDAO;
import com.odontocore.model.Usuario;
import com.odontocore.util.MySqlConexion;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAOImpl implements UsuarioDAO {

    @Override
    public Usuario validarUsuario(String nombreUsuario, String passwordIngresada) {
        Usuario usuarioValidado = null;
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM Usuario WHERE nombreUsuario = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setString(1, nombreUsuario);
            rs = pstm.executeQuery();

            if (rs.next()) {
                String hashGuardado = rs.getString("password");

                if (BCrypt.checkpw(passwordIngresada, hashGuardado)) {
                    usuarioValidado = mapResultSetToUsuario(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al validar usuario: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, rs);
        }
        return usuarioValidado;
    }

    @Override
    public int registrar(Usuario usuario) {
        int resultado = 0;
        Connection cn = null;
        PreparedStatement pstm = null;
        String sql = "INSERT INTO Usuario (nombreUsuario, password, rol, idOdontologo) VALUES (?, ?, ?, ?)";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);

            String hashPassword = BCrypt.hashpw(usuario.getPassword(), BCrypt.gensalt());

            pstm.setString(1, usuario.getNombreUsuario());
            pstm.setString(2, hashPassword);
            pstm.setString(3, usuario.getRol());

            if (usuario.getIdOdontologo() != null) {
                pstm.setInt(4, usuario.getIdOdontologo());
            } else {
                pstm.setNull(4, java.sql.Types.INTEGER);
            }

            resultado = pstm.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al registrar usuario: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, null);
        }
        return resultado;
    }

    @Override
    public int actualizar(Usuario usuario) {
        int resultado = 0;
        Connection cn = null;
        PreparedStatement pstm = null;

        String sqlBase = "UPDATE Usuario SET nombreUsuario = ?, rol = ?, idOdontologo = ? WHERE idUsuario = ?";
        String sqlConPassword = "UPDATE Usuario SET nombreUsuario = ?, password = ?, rol = ?, idOdontologo = ? WHERE idUsuario = ?";

        boolean actualizaPassword = (usuario.getPassword() != null && !usuario.getPassword().isEmpty());

        try {
            cn = MySqlConexion.getConexion();
            if (actualizaPassword) {
                pstm = cn.prepareStatement(sqlConPassword);
                String hashPassword = BCrypt.hashpw(usuario.getPassword(), BCrypt.gensalt());
                pstm.setString(1, usuario.getNombreUsuario());
                pstm.setString(2, hashPassword);
                pstm.setString(3, usuario.getRol());
                if (usuario.getIdOdontologo() != null) {
                    pstm.setInt(4, usuario.getIdOdontologo());
                } else {
                    pstm.setNull(4, java.sql.Types.INTEGER);
                }
                pstm.setInt(5, usuario.getIdUsuario());
            } else {
                pstm = cn.prepareStatement(sqlBase);
                pstm.setString(1, usuario.getNombreUsuario());
                pstm.setString(2, usuario.getRol());
                if (usuario.getIdOdontologo() != null) {
                    pstm.setInt(3, usuario.getIdOdontologo());
                } else {
                    pstm.setNull(3, java.sql.Types.INTEGER);
                }
                pstm.setInt(4, usuario.getIdUsuario());
            }

            resultado = pstm.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al actualizar usuario: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, null);
        }

        return resultado;
    }

    @Override
    public int eliminar(int idUsuario) {
        int resultado = 0;
        Connection cn = null;
        PreparedStatement pstm = null;
        String sql = "DELETE FROM Usuario WHERE idUsuario = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setInt(1, idUsuario);
            resultado = pstm.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, null);
        }

        return resultado;
    }

    @Override
    public Usuario buscarPorId(int idUsuario) {
        Usuario usuarioEncontrado = null;
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM Usuario WHERE idUsuario = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setInt(1, idUsuario);
            rs = pstm.executeQuery();

            if (rs.next()) {
                usuarioEncontrado = mapResultSetToUsuario(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar usuario por ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, rs);
        }
        return usuarioEncontrado;
    }

    @Override
    public Usuario buscarPorNombreUsuario(String nombreUsuario) {
        Usuario usuarioEncontrado = null;
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM Usuario WHERE nombreUsuario = ?";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            pstm.setString(1, nombreUsuario);
            rs = pstm.executeQuery();

            if (rs.next()) {
                usuarioEncontrado = mapResultSetToUsuario(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar usuario por nombre de usuario: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, rs);
        }
        return usuarioEncontrado;
    }

    @Override
    public List<Usuario> listar() {
        List<Usuario> listaUsuarios = new ArrayList<>();
        Connection cn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM Usuario ORDER BY nombreUsuario";

        try {
            cn = MySqlConexion.getConexion();
            pstm = cn.prepareStatement(sql);
            rs = pstm.executeQuery();

            while (rs.next()) {
                Usuario usuario = mapResultSetToUsuario(rs);
                listaUsuarios.add(usuario);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar usuarios: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cerrarRecursos(cn, pstm, rs);
        }

        return listaUsuarios;
    }

    // Mapea ResultSet a Usuario
    private Usuario mapResultSetToUsuario(ResultSet rs) throws SQLException {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(rs.getInt("idUsuario"));
        usuario.setNombreUsuario(rs.getString("nombreUsuario"));
        usuario.setRol(rs.getString("rol"));

        Object idOdontologoObj = rs.getObject("idOdontologo");
        if (idOdontologoObj != null) {
            usuario.setIdOdontologo(rs.getInt("idOdontologo"));
        } else {
            usuario.setIdOdontologo(null);
        }

        return usuario;
    }

    // Cierra recursos JDBC
    private void cerrarRecursos(Connection cn, PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (cn != null) MySqlConexion.cerrarConexion(cn);
        } catch (SQLException e) {
            System.err.println("Error al cerrar recursos JDBC: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
