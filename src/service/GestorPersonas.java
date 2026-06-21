package service;

import model.Contacto;
import model.Direccion;
import model.Persona;
import util.Validador;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Clase GestorPersonas.
 *
 * Es la clase de "servicio" (service) del proyecto. Se encarga de:
 *  - Leer el archivo de texto con los datos de las personas.
 *  - Validar los datos con la clase Validador (try-catch).
 *  - Construir objetos Persona aplicando COMPOSICION (Direccion y Contacto).
 *  - Almacenar los objetos en una coleccion ArrayList.
 *  - Ofrecer operaciones de busqueda y filtrado.
 */
public class GestorPersonas {

    // Coleccion generica que almacena las personas
    private ArrayList<Persona> personas;

    // Constructor: inicializa la coleccion
    public GestorPersonas() {
        this.personas = new ArrayList<>();
    }

    /**
     * Lee el archivo indicado, valida y carga las personas en la coleccion.
     *
     * @param ruta ruta del archivo .txt a leer.
     */
    public void cargarDesdeArchivo(String ruta) {

        // try-with-resources: cierra el archivo automaticamente
        try (BufferedReader lector = new BufferedReader(new FileReader(ruta))) {

            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                // Se ignoran las lineas vacias
                if (linea.trim().isEmpty()) {
                    continue;
                }

                // try-catch interno: si una linea es invalida, se omite
                // pero el programa continua con las demas
                try {
                    String[] d = linea.split(";");

                    // Se valida que la linea tenga los 8 campos esperados
                    if (d.length != 8) {
                        throw new IllegalArgumentException("Se esperaban 8 campos y se encontraron " + d.length);
                    }

                    String nombre = d[0].trim();
                    String rut = d[1].trim();
                    String tipo = d[2].trim();
                    String calle = d[3].trim();
                    String ciudad = d[4].trim();
                    String region = d[5].trim();
                    String telefono = d[6].trim();
                    String email = d[7].trim();

                    // Validaciones basicas
                    Validador.validarNoVacio(nombre, "nombre");
                    Validador.validarNoVacio(rut, "rut");
                    Validador.validarTipo(tipo);
                    Validador.validarEmail(email);

                    // COMPOSICION: se crean los objetos Direccion y Contacto
                    Direccion direccion = new Direccion(calle, ciudad, region);
                    Contacto contacto = new Contacto(telefono, email);

                    // Se crea la Persona que contiene a Direccion y Contacto
                    Persona persona = new Persona(nombre, rut, tipo, direccion, contacto);

                    // Se agrega a la coleccion
                    personas.add(persona);

                } catch (IllegalArgumentException e) {
                    System.out.println("Linea " + numeroLinea + " omitida: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    /**
     * Devuelve todas las personas cargadas.
     */
    public ArrayList<Persona> getPersonas() {
        return personas;
    }

    /**
     * Busca personas por tipo (Guia, Operador o Proveedor).
     *
     * @param tipo tipo a buscar.
     * @return lista de personas que coinciden.
     */
    public ArrayList<Persona> buscarPorTipo(String tipo) {
        ArrayList<Persona> resultado = new ArrayList<>();
        for (Persona p : personas) {
            if (p.getTipo().equalsIgnoreCase(tipo)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    /**
     * Busca personas que vivan en una ciudad determinada.
     *
     * @param ciudad ciudad a buscar.
     * @return lista de personas que coinciden.
     */
    public ArrayList<Persona> buscarPorCiudad(String ciudad) {
        ArrayList<Persona> resultado = new ArrayList<>();
        for (Persona p : personas) {
            // La ciudad esta dentro del objeto Direccion (composicion):
            // primero obtenemos la Direccion de la persona, y de ella la ciudad
            if (p.getDireccion().getCiudad().equalsIgnoreCase(ciudad)) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}