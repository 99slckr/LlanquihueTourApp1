package model;

/**
 * Clase Contacto.
 *
 * Representa los datos de contacto de una persona. Al igual que Direccion,
 * se usa por COMPOSICION dentro de la clase Persona
 * (una Persona "tiene un" Contacto).
 */
public class Contacto {

    // Atributos privados (encapsulamiento)
    private String telefono;
    private String email;

    // Constructor
    public Contacto(String telefono, String email) {
        this.telefono = telefono;
        this.email = email;
    }

    // Getters y Setters
    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // toString
    @Override
    public String toString() {
        return "Contacto{" +
                "telefono='" + telefono + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}