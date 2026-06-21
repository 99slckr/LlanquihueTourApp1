package util;

/**
 * Clase Validador.
 *
 * Contiene metodos de utilidad (util) para validar los datos leidos
 * desde el archivo antes de crear los objetos. Si un dato no es valido,
 * lanza una excepcion que sera capturada con try-catch en el servicio.
 */
public class Validador {

    /**
     * Valida que un campo de texto no este vacio.
     *
     * @param valor valor a validar
     * @param campo nombre del campo (para el mensaje de error)
     */
    public static void validarNoVacio(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo '" + campo + "' no puede estar vacio.");
        }
    }

    /**
     * Valida que el email tenga un formato basico (contenga '@' y '.').
     *
     * @param email correo a validar
     */
    public static void validarEmail(String email) {
        if (email == null || !email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("El email '" + email + "' no tiene un formato valido.");
        }
    }

    /**
     * Valida que el tipo de persona sea uno de los permitidos.
     *
     * @param tipo tipo a validar
     */
    public static void validarTipo(String tipo) {
        if (!(tipo.equalsIgnoreCase("Guia")
                || tipo.equalsIgnoreCase("Operador")
                || tipo.equalsIgnoreCase("Proveedor"))) {
            throw new IllegalArgumentException("El tipo '" + tipo
                    + "' no es valido (debe ser Guia, Operador o Proveedor).");
        }
    }
}