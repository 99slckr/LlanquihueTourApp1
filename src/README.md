# Llanquihue Tour - Sistema de Gestión de Personas

Aplicación de consola en Java para la agencia de turismo **Llanquihue Tour**, que gestiona las personas vinculadas a su operación (guías, operadores y proveedores) cargándolas desde un archivo externo hacia una colección de objetos.

## Descripción

La agencia Llanquihue Tour necesitaba reemplazar sus procesos manuales por una herramienta que permitiera registrar, consultar y filtrar de forma eficiente los datos de las personas con las que trabaja. Este módulo lee los datos desde un archivo `.txt`, los valida, crea objetos `Persona` (aplicando composición con `Direccion` y `Contacto`), los almacena en un `ArrayList` y permite recorrerlos y buscarlos por consola.

El proyecto está organizado de forma modular en paquetes funcionales y aplica buenas prácticas de Programación Orientada a Objetos (encapsulamiento, composición y validaciones).

## Paquetes utilizados y clases implementadas

```
LlanquihueTourApp1/
├── src/
│   ├── model/                    # Clases del dominio
│   │   ├── Persona.java          # Clase principal (usa composición)
│   │   ├── Direccion.java        # Compuesta dentro de Persona
│   │   └── Contacto.java         # Compuesto dentro de Persona
│   ├── util/                     # Utilidades
│   │   └── Validador.java        # Validaciones básicas de los datos
│   ├── service/                  # Lógica de negocio
│   │   └── GestorPersonas.java   # Lee el archivo, valida, llena el ArrayList y busca
│   └── app/                      # Punto de entrada
│       └── Main.java             # Ejecuta carga, recorrido y búsquedas
├── resources/
│   └── personas.txt              # Datos de las personas (separados por ;)
├── .gitignore
└── README.md
```

### Rol de cada clase

- **`model/Persona`**: clase principal del dominio. Aplica **composición**: contiene un objeto `Direccion` y un objeto `Contacto` como atributos. Incluye atributos `private`, constructor, getters/setters y `toString()`.
- **`model/Direccion`**: representa la dirección (calle, ciudad, región). Forma parte de `Persona` por composición.
- **`model/Contacto`**: representa los datos de contacto (teléfono, email). Forma parte de `Persona` por composición.
- **`util/Validador`**: métodos estáticos que validan los datos (campos no vacíos, formato de email, tipo permitido). Lanza excepciones que se capturan con `try-catch`.
- **`service/GestorPersonas`**: lee el archivo línea por línea, separa con `.split(";")`, valida, construye los objetos y los guarda en un `ArrayList`. Ofrece búsqueda por tipo y por ciudad.
- **`app/Main`**: clase principal que ejecuta el programa.

## Conceptos aplicados

- Encapsulamiento: atributos `private` con getters y setters.
- Composición: `Persona` contiene objetos `Direccion` y `Contacto`.
- Colecciones genéricas: `ArrayList<Persona>`.
- Lectura de archivos externos y separación con `.split(";")`.
- Validación de datos con `try-catch`.
- Recorrido, búsqueda y filtrado de la colección (por tipo y por ciudad).

## Formato del archivo de datos

Cada línea de `personas.txt` representa una persona con 8 campos separados por punto y coma (`;`):

```
nombre;rut;tipo;calle;ciudad;region;telefono;email
```

Ejemplo:

```
Maria Gonzalez;12345678-9;Guia;Av. Lago 123;Llanquihue;Los Lagos;+56912345678;maria.gonzalez@mail.com
```

El campo `tipo` debe ser: `Guia`, `Operador` o `Proveedor`.

## Cómo ejecutar el programa

### Desde IntelliJ IDEA

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `src/app/Main.java`.
3. Hacer clic en el botón Run junto al método main.

### Desde la terminal

Desde la carpeta raíz del proyecto:

```
javac -d out src/model/*.java src/util/*.java src/service/*.java src/app/*.java
java -cp out app.Main
```

## Autor

- Autor: Andrés Acuña
- Asignatura: Desarrollo Orientado a Objetos