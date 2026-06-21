package model;

/**
 * Clase Direccion.
 *
 * Representa la direccion de una persona. Esta clase se usa por COMPOSICION
 * dentro de la clase Persona (una Persona "tiene una" Direccion).
 */
public class Direccion {

    // Atributos privados (encapsulamiento)
    private String calle;
    private String ciudad;
    private String region;

    // Constructor
    public Direccion(String calle, String ciudad, String region) {
        this.calle = calle;
        this.ciudad = ciudad;
        this.region = region;
    }

    // Getters y Setters
    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    // toString
    @Override
    public String toString() {
        return "Direccion{" +
                "calle='" + calle + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", region='" + region + '\'' +
                '}';
    }
}