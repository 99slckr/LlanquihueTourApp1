package model;

/**
 * Clase Persona.
 *
 * Representa a una persona vinculada a la agencia Llanquihue Tour
 * (guia, operador o proveedor).
 *
 * Aplica COMPOSICION: una Persona "tiene una" Direccion y "tiene un" Contacto.
 * Es decir, contiene objetos de las clases Direccion y Contacto como atributos.
 */
public class Persona {

    // Atributos privados (encapsulamiento)
    private String nombre;
    private String rut;
    private String tipo;          // Guia, Operador o Proveedor

    // COMPOSICION: Persona contiene objetos de otras clases
    private Direccion direccion;  // una Persona tiene una Direccion
    private Contacto contacto;    // una Persona tiene un Contacto

    // Constructor
    public Persona(String nombre, String rut, String tipo,
                   Direccion direccion, Contacto contacto) {
        this.nombre = nombre;
        this.rut = rut;
        this.tipo = tipo;
        this.direccion = direccion;
        this.contacto = contacto;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public Contacto getContacto() {
        return contacto;
    }

    public void setContacto(Contacto contacto) {
        this.contacto = contacto;
    }

    // toString: usa los toString() de Direccion y Contacto (composicion)

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", rut='" + rut + '\'' +
                ", tipo='" + tipo + '\'' +
                ", direccion=" + direccion +
                ", contacto=" + contacto +
                '}';
    }
}
