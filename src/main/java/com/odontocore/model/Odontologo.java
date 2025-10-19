package com.odontocore.model;

public class Odontologo {

    private int idOdontologo;
    private String nombres;
    private String apellidos;
    private String especialidad;
    private boolean activo;

    //constructor vacío
    public Odontologo() {
    }

    //constructor con campos
    public Odontologo(int idOdontologo, String nombres, String apellidos, String especialidad, boolean activo) {
        this.idOdontologo = idOdontologo;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.especialidad = especialidad;
        this.activo = activo;
    }


    public int getIdOdontologo() {
        return idOdontologo;
    }

    public void setIdOdontologo(int idOdontologo) {
        this.idOdontologo = idOdontologo;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

}
