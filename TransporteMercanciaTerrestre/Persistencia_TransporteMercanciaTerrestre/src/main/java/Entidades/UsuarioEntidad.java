/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import org.bson.types.ObjectId;

/**
 *
 * @author Jaime
 */
public class UsuarioEntidad {
    
    private ObjectId idUsuario;
    private String nombre;
    private String contrasenia;

    public UsuarioEntidad() {
    }

    public UsuarioEntidad(ObjectId idUsuario, String nombre, String contrasenia) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.contrasenia = contrasenia;
    }

    public ObjectId getId() {
        return idUsuario;
    }

    public void setId(ObjectId idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }
    

}
