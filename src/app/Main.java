package app;

import model.Persona;
import service.GestorPersonas;

import java.util.ArrayList;

/**
 * Clase Main.
 *
 * Punto de entrada del programa. Realiza:
 *  1. Carga de las personas desde el archivo (con validacion).
 *  2. Recorrido y muestra de toda la coleccion.
 *  3. Busqueda/filtrado por tipo y por ciudad.
 *  4. Impresion de los resultados por consola.
 */
public class Main {

    public static void main(String[] args) {

        // Ruta del archivo de datos dentro de la carpeta resources/
        String ruta = "resources/personas.txt";

        // Se crea el gestor (service) y se cargan las personas
        GestorPersonas gestor = new GestorPersonas();
        gestor.cargarDesdeArchivo(ruta);

        // ------------------------------------------------------------
        // 1. Recorrido: mostrar todas las personas de la coleccion
        // ------------------------------------------------------------
        System.out.println("=== LISTADO COMPLETO DE PERSONAS ===");
        for (Persona p : gestor.getPersonas()) {
            System.out.println(p);
        }
        System.out.println("Total de personas cargadas: " + gestor.getPersonas().size());

        // ------------------------------------------------------------
        // 2. Busqueda por tipo: Guia
        // ------------------------------------------------------------
        System.out.println("\n=== BUSQUEDA: Personas de tipo GUIA ===");
        ArrayList<Persona> guias = gestor.buscarPorTipo("Guia");
        for (Persona p : guias) {
            System.out.println(p);
        }
        System.out.println("Total de guias: " + guias.size());

        // ------------------------------------------------------------
        // 3. Busqueda por ciudad: Puerto Varas
        // ------------------------------------------------------------
        System.out.println("\n=== BUSQUEDA: Personas en PUERTO VARAS ===");
        ArrayList<Persona> porCiudad = gestor.buscarPorCiudad("Puerto Varas");
        for (Persona p : porCiudad) {
            System.out.println(p);
        }
        System.out.println("Total en Puerto Varas: " + porCiudad.size());
    }
}
