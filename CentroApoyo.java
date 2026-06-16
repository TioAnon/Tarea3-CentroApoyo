import java.util.*;
import java.util.stream.*;

/**
 * CentroApoyo - Sistema de Centro de Apoyo Académico
 * PTEC102 – Tarea 3 – Opción B (Java con Stream API)
 *
 * Gestiona una base de conocimiento de estudiantes con nombre, curso y nota,
 * y permite realizar consultas interactivas, verificar estados académicos
 * y ejecutar una calculadora básica.
 *
 * @author Estudiante PTEC102
 * @version 1.0
 */
public class CentroApoyo {

    // ─────────────────────────────────────────────
    // Clase interna: Estudiante
    // ─────────────────────────────────────────────

    /**
     * Representa a un estudiante con nombre, curso y nota.
     */
    static class Estudiante {
        private final String nombre;
        private final String curso;
        private final double nota;

        /**
         * Constructor del estudiante.
         *
         * @param nombre Nombre del estudiante
         * @param curso  Curso al que pertenece
         * @param nota   Nota obtenida (escala 1.0 a 7.0)
         */
        public Estudiante(String nombre, String curso, double nota) {
            this.nombre = nombre;
            this.curso  = curso;
            this.nota   = nota;
        }

        /** @return Nombre del estudiante */
        public String getNombre() { return nombre; }

        /** @return Curso del estudiante */
        public String getCurso()  { return curso; }

        /** @return Nota del estudiante */
        public double getNota()   { return nota; }

        @Override
        public String toString() {
            return String.format("%-20s | %-20s | %.1f", nombre, curso, nota);
        }
    }

    // ─────────────────────────────────────────────
    // Base de conocimiento: 32 estudiantes
    // ─────────────────────────────────────────────

    /** Lista principal de estudiantes del sistema */
    private static final List<Estudiante> estudiantes = Arrays.asList(
            // Curso: Programación
            new Estudiante("Ana González",      "Programación",   6.5),
            new Estudiante("Carlos Pérez",      "Programación",   4.2),
            new Estudiante("María Rodríguez",   "Programación",   3.8),
            new Estudiante("Luis Martínez",     "Programación",   5.0),
            new Estudiante("Sofía Herrera",     "Programación",   2.9),
            new Estudiante("Diego Castillo",    "Programación",   6.0),
            new Estudiante("Valentina Mora",    "Programación",   4.8),

            // Curso: Matemáticas
            new Estudiante("Matías Torres",     "Matemáticas",    3.5),
            new Estudiante("Camila Reyes",      "Matemáticas",    5.7),
            new Estudiante("Nicolás Vargas",    "Matemáticas",    4.0),
            new Estudiante("Isabella Soto",     "Matemáticas",    6.2),
            new Estudiante("Sebastián Fuentes", "Matemáticas",    3.1),
            new Estudiante("Daniela Castro",    "Matemáticas",    5.5),

            // Curso: Redes
            new Estudiante("Felipe Ramírez",    "Redes",          4.5),
            new Estudiante("Javiera Morales",   "Redes",          3.9),
            new Estudiante("Tomás Díaz",        "Redes",          5.2),
            new Estudiante("Antonia Flores",    "Redes",          6.8),
            new Estudiante("Martín Rojas",      "Redes",          2.5),
            new Estudiante("Constanza Silva",   "Redes",          4.1),

            // Curso: Bases de Datos
            new Estudiante("Pablo Núñez",       "Bases de Datos", 6.3),
            new Estudiante("Gabriela Muñoz",    "Bases de Datos", 3.6),
            new Estudiante("Rodrigo Ortiz",     "Bases de Datos", 4.7),
            new Estudiante("Fernanda Vega",     "Bases de Datos", 5.9),
            new Estudiante("Ignacio Mendoza",   "Bases de Datos", 3.2),

            // Curso: Inglés Técnico
            new Estudiante("Lucía Espinoza",    "Inglés Técnico", 5.4),
            new Estudiante("Javier Ibáñez",     "Inglés Técnico", 4.3),
            new Estudiante("Renata Guerrero",   "Inglés Técnico", 6.1),
            new Estudiante("Emilio Contreras",  "Inglés Técnico", 3.7),
            new Estudiante("Pilar Acevedo",     "Inglés Técnico", 2.8),

            // Curso: Sistemas Operativos
            new Estudiante("Andrés Meza",       "Sistemas Operativos", 5.6),
            new Estudiante("Catalina Pizarro",  "Sistemas Operativos", 4.9),
            new Estudiante("Bastián Salinas",   "Sistemas Operativos", 3.3)
    );

    // ─────────────────────────────────────────────
    // Métodos de consulta con Stream API
    // ─────────────────────────────────────────────

    /**
     * Verifica si un estudiante pertenece a un curso específico.
     * Utiliza Stream + filter + anyMatch.
     *
     * @param nombre Nombre del estudiante (insensible a mayúsculas)
     * @param curso  Nombre del curso (insensible a mayúsculas)
     * @return true si el estudiante pertenece al curso, false si no
     */
    public static boolean perteneceACurso(String nombre, String curso) {
        return estudiantes.stream()
                .filter(e -> e.getNombre().equalsIgnoreCase(nombre))
                .anyMatch(e -> e.getCurso().equalsIgnoreCase(curso));
    }

    /**
     * Determina si un estudiante está aprobado (nota >= 4.0).
     * Utiliza Stream + filter + anyMatch.
     *
     * @param nombre Nombre del estudiante
     * @return true si el estudiante está aprobado
     */
    public static boolean estaAprobado(String nombre) {
        return estudiantes.stream()
                .filter(e -> e.getNombre().equalsIgnoreCase(nombre))
                .anyMatch(e -> e.getNota() >= 4.0);
    }

    /**
     * Determina si un estudiante está reprobado (nota < 4.0).
     * Utiliza Stream + filter + anyMatch.
     *
     * @param nombre Nombre del estudiante
     * @return true si el estudiante está reprobado
     */
    public static boolean estaReprobado(String nombre) {
        return estudiantes.stream()
                .filter(e -> e.getNombre().equalsIgnoreCase(nombre))
                .anyMatch(e -> e.getNota() < 4.0);
    }

    // ─────────────────────────────────────────────
    // Consulta interactiva por consola
    // ─────────────────────────────────────────────

    /**
     * Solicita el nombre de un estudiante por consola, busca su registro
     * con Stream y muestra su nota y estado académico (aprobado/reprobado).
     *
     * @param scanner Scanner de entrada del usuario
     */
    public static void mostrarEstadoEstudiante(Scanner scanner) {
        System.out.print("\nIngrese el nombre del estudiante: ");
        String nombre = scanner.nextLine().trim();

        // Buscar al estudiante con Stream
        Optional<Estudiante> resultado = estudiantes.stream()
                .filter(e -> e.getNombre().equalsIgnoreCase(nombre))
                .findFirst();

        if (resultado.isPresent()) {
            Estudiante e = resultado.get();
            String estado = (e.getNota() >= 4.0) ? "APROBADO ✓" : "REPROBADO ✗";
            System.out.println("──────────────────────────────────────");
            System.out.println("  Estudiante : " + e.getNombre());
            System.out.println("  Curso      : " + e.getCurso());
            System.out.printf( "  Nota       : %.1f%n", e.getNota());
            System.out.println("  Estado     : " + estado);
            System.out.println("──────────────────────────────────────");
        } else {
            System.out.println("⚠ Estudiante \"" + nombre + "\" no encontrado en el sistema.");
        }
    }

    // ─────────────────────────────────────────────
    // Calculadora básica
    // ─────────────────────────────────────────────

    /**
     * Solicita dos números y una operación básica (+, -, *, /) por consola
     * y muestra el resultado correspondiente.
     *
     * @param scanner Scanner de entrada del usuario
     */
    public static void calculadora(Scanner scanner) {
        System.out.println("\n── Calculadora ──────────────────────────");
        double num1 = 0, num2 = 0;

        // Leer primer número
        boolean entradaValida = false;
        while (!entradaValida) {
            try {
                System.out.print("Ingrese el primer número  : ");
                num1 = Double.parseDouble(scanner.nextLine().trim());
                entradaValida = true;
            } catch (NumberFormatException ex) {
                System.out.println("⚠ Valor no válido. Intente de nuevo.");
            }
        }

        // Leer operación
        System.out.print("Ingrese la operación (+, -, *, /): ");
        String operacion = scanner.nextLine().trim();

        // Leer segundo número
        entradaValida = false;
        while (!entradaValida) {
            try {
                System.out.print("Ingrese el segundo número : ");
                num2 = Double.parseDouble(scanner.nextLine().trim());
                entradaValida = true;
            } catch (NumberFormatException ex) {
                System.out.println("⚠ Valor no válido. Intente de nuevo.");
            }
        }

        // Calcular resultado
        System.out.println("──────────────────────────────────────");
        switch (operacion) {
            case "+":
                System.out.printf("  %.2f + %.2f = %.2f%n", num1, num2, num1 + num2);
                break;
            case "-":
                System.out.printf("  %.2f - %.2f = %.2f%n", num1, num2, num1 - num2);
                break;
            case "*":
                System.out.printf("  %.2f * %.2f = %.2f%n", num1, num2, num1 * num2);
                break;
            case "/":
                if (num2 == 0) {
                    System.out.println("⚠ Error: división por cero no permitida.");
                } else {
                    System.out.printf("  %.2f / %.2f = %.2f%n", num1, num2, num1 / num2);
                }
                break;
            default:
                System.out.println("⚠ Operación \"" + operacion + "\" no reconocida.");
        }
        System.out.println("──────────────────────────────────────");
    }

    // ─────────────────────────────────────────────
    // Funciones auxiliares del menú
    // ─────────────────────────────────────────────

    /**
     * Muestra la lista completa de estudiantes en el sistema.
     * Utiliza Stream + forEach para recorrer la colección.
     */
    public static void listarEstudiantes() {
        System.out.println("\n── Lista de Estudiantes ─────────────────────────────────────────");
        System.out.printf("%-20s | %-20s | %s%n", "Nombre", "Curso", "Nota");
        System.out.println("-".repeat(55));
        estudiantes.stream().forEach(System.out::println);
        System.out.println("Total: " + estudiantes.size() + " estudiantes.");
        System.out.println("─".repeat(55));
    }

    /**
     * Permite verificar si un estudiante pertenece a un curso específico.
     *
     * @param scanner Scanner de entrada del usuario
     */
    public static void consultarPertenencia(Scanner scanner) {
        System.out.println("\n── Consultar Pertenencia a Curso ────────");
        System.out.print("Nombre del estudiante: ");
        String nombre = scanner.nextLine().trim();
        System.out.print("Nombre del curso     : ");
        String curso = scanner.nextLine().trim();

        boolean pertenece = perteneceACurso(nombre, curso);
        System.out.println("──────────────────────────────────────");
        if (pertenece) {
            System.out.println("  ✓ " + nombre + " SÍ pertenece al curso \"" + curso + "\".");
        } else {
            System.out.println("  ✗ " + nombre + " NO pertenece al curso \"" + curso + "\".");
        }
        System.out.println("──────────────────────────────────────");
    }

    /**
     * Muestra estadísticas generales usando Stream API.
     */
    public static void mostrarEstadisticas() {
        System.out.println("\n── Estadísticas Generales ───────────────");

        // Promedio general usando Stream + mapToDouble + average
        OptionalDouble promedio = estudiantes.stream()
                .mapToDouble(Estudiante::getNota)
                .average();

        // Contar aprobados y reprobados con Stream + filter + count
        long aprobados  = estudiantes.stream().filter(e -> e.getNota() >= 4.0).count();
        long reprobados = estudiantes.stream().filter(e -> e.getNota() <  4.0).count();

        // Nota máxima y mínima
        OptionalDouble notaMax = estudiantes.stream().mapToDouble(Estudiante::getNota).max();
        OptionalDouble notaMin = estudiantes.stream().mapToDouble(Estudiante::getNota).min();

        System.out.println("  Total estudiantes  : " + estudiantes.size());
        System.out.printf( "  Promedio general   : %.2f%n", promedio.orElse(0));
        System.out.println("  Aprobados          : " + aprobados);
        System.out.println("  Reprobados         : " + reprobados);
        System.out.printf( "  Nota más alta      : %.1f%n", notaMax.orElse(0));
        System.out.printf( "  Nota más baja      : %.1f%n", notaMin.orElse(0));
        System.out.println("──────────────────────────────────────");
    }

    // ─────────────────────────────────────────────
    // Menú principal
    // ─────────────────────────────────────────────

    /**
     * Menú interactivo principal del sistema.
     * Utiliza un bucle do-while que se repite hasta que el usuario elija salir.
     *
     * @param scanner Scanner de entrada del usuario
     */
    public static void menu(Scanner scanner) {
        int opcion;

        do {
            // Mostrar menú
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║   CENTRO DE APOYO ACADÉMICO          ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Consultar estado de estudiante   ║");
            System.out.println("║  2. Verificar pertenencia a curso    ║");
            System.out.println("║  3. Listar todos los estudiantes     ║");
            System.out.println("║  4. Estadísticas generales           ║");
            System.out.println("║  5. Calculadora                      ║");
            System.out.println("║  0. Salir                            ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("  Seleccione una opción: ");

            // Leer opción con validación
            try {
                opcion = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException ex) {
                opcion = -1; // opción inválida, el bucle vuelve a mostrar el menú
            }

            // Ejecutar la opción seleccionada
            switch (opcion) {
                case 1:
                    mostrarEstadoEstudiante(scanner);
                    break;
                case 2:
                    consultarPertenencia(scanner);
                    break;
                case 3:
                    listarEstudiantes();
                    break;
                case 4:
                    mostrarEstadisticas();
                    break;
                case 5:
                    calculadora(scanner);
                    break;
                case 0:
                    System.out.println("\n¡Hasta luego! Cerrando el sistema...");
                    break;
                default:
                    System.out.println("⚠ Opción no válida. Ingrese un número del 0 al 5.");
            }

        } while (opcion != 0); // El bucle termina cuando el usuario elige salir
    }

    // ─────────────────────────────────────────────
    // Punto de entrada del programa
    // ─────────────────────────────────────────────

    /**
     * Método principal. Inicializa el Scanner y lanza el menú interactivo.
     *
     * @param args Argumentos de línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        System.out.println("════════════════════════════════════════");
        System.out.println("  Sistema de Centro de Apoyo Académico");
        System.out.println("  PTEC102 – Tarea 3");
        System.out.println("════════════════════════════════════════");

        Scanner scanner = new Scanner(System.in);
        menu(scanner);
        scanner.close();
    }
}