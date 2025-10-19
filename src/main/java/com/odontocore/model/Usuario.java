package com.odontocore.model;

public class Usuario {

    private int idUsuario;
    private String nombreUsuario;
    private String password;
    private String rol;
    private Integer idOdontologo;//fk aa la tabla Odontologo

    
    public Usuario() {
    }

    //Constructor con campos
    public Usuario(int idUsuario, String nombreUsuario, String password, String rol, Integer idOdontologo) {
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.password = password;
        this.rol = rol;
        this.idOdontologo = idOdontologo;
    }

    // getters y seetters 

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
    
    public Integer getIdOdontologo() {
        return idOdontologo;
    }
    
    public void setIdOdontologo(Integer idOdontologo) {
        this.idOdontologo = idOdontologo;
    }


}
