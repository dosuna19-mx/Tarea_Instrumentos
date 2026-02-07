/**
 * Taller de los instrumentos
 * para medir o manejar el
 * estres y la ansiedad
 *
 * @author Daniel Antonio Osuna Osuna
 * @version 1.0
 **/

import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        // Inicializar objetos
        IOArchivo io = new IOArchivo();
        Coleccion miColeccion = new Coleccion();
        Control control = new Control(miColeccion);

        String archivo = "datos_instrumentos.txt";

        // Cargar informacion
        io.cargarDesdeArchivo(archivo, miColeccion);

        // Condicion, en caso de que el archivo este vacio
        if (miColeccion.getInstrumentos().isEmpty()) {
            miColeccion.agregar(new Instrumento(100, "Evaluación de la percepción del estrés", "identificar", "test", "Andres Maximiliano", false, true, true, true, "Avenida Alamos 1423"));
            miColeccion.agregar(new Instrumento(101, "Preguntas sobre el sentimiento", "identificar", "escala", "Lorena Villafontana", true, false, true, true, "Avenida Venustiano Carranza 102"));
            miColeccion.agregar(new Instrumento(103, "Manejo del Estrés", "manejar", "cuestionario", "Ernesto Fonseca", true, false, false, true, "Avenida Porticos del Valle 1139"));
            miColeccion.agregar(new Instrumento(104, "Peguntas de interes personal", "manejar", "escala", "Ernesto Fonseca", false, false, false, true, "Avenida Porticos del Valle 1139"));
        }

        System.out.println("\n------------------");
        System.out.println("SISTEMA APA");
        System.out.println("------------------");

        // Buscar por Autor
        System.out.println("\nInstrumentos de Ernesto:");
        control.consultarAutor("Ernesto Fonseca").forEach(System.out::println);
        System.out.println("------------------");

        // Buscar por Tipo
        System.out.println("\nInstrumentos para IDENTIFICAR:");
        control.consultarTipo("identificar").forEach(System.out::println);
        System.out.println("------------------");

        // Buscar por Forma
        System.out.println("\nConsulta por FORMA:");
        control.consultarForma("test").forEach(System.out::println);
        System.out.println("------------------");

        // Buscar por condicion
        System.out.println("\nConsulta por CONDICION:");
        control.consultarCondicion("ansiedad").forEach(System.out::println);
        System.out.println("------------------");

        // BUSCAR CONDICION Y EVALUADO (TRUE)
        System.out.println("\nConsulta por CONDICION y EVALUACION:");
        control.consultarCondicionEvaluado("ansiedad").forEach(System.out::println);
        System.out.println("------------------");

        // Ordenar por Clave
        System.out.println("\nLista ordenada por CLAVE:");
        control.ordenarPorClave().forEach(System.out::println);
        System.out.println("------------------");

        // Eliminar por clave
        System.out.println("\nEliminar clave 101");
        control.eliminarPorClave(101);
        System.out.println("------------------");

        System.out.println("Lista con clave eliminada:");
        control.ordenarPorClave().forEach(System.out::println);
        System.out.println("------------------");

        // Guardado del archivo (con clave eliminada)
        io.guardarEnArchivo(archivo, miColeccion);
    }
}