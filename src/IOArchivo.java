import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Paths;

public class IOArchivo {

    public void guardarEnArchivo(String nombreArchivo, Coleccion coleccion) {
        ArrayList<Instrumento> listaInstrumentos = coleccion.getInstrumentos();
        try (FileWriter writer = new FileWriter(nombreArchivo)) {
            for (Instrumento i : listaInstrumentos) {
                String linea = String.format("%d,%s,%s,%s,%s,%b,%b,%b,%b,%s\n",
                        i.getClave(), i.getNombre(), i.getTipo(), i.getForma(),
                        i.getAutor(), i.isEstres(), i.isAnsiedad(),
                        i.isConfiable(), i.isValidez(), i.getCita());
                writer.write(linea);
            }
            System.out.println("Datos guardados exitosamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public void cargarDesdeArchivo(String nombreArchivo, Coleccion coleccion) {
        ArrayList<Instrumento> listaInstrumentos = coleccion.getInstrumentos();
        try {
            List<String> lineas = Files.readAllLines(Paths.get(nombreArchivo));
            for (String linea : lineas) {
                String[] datos = linea.split(",");
                int clave = Integer.parseInt(datos[0]);
                boolean estres = Boolean.parseBoolean(datos[5]);
                boolean ansiedad = Boolean.parseBoolean(datos[6]);
                boolean confiable = Boolean.parseBoolean(datos[7]);
                boolean validez = Boolean.parseBoolean(datos[8]);

                Instrumento nuevo = new Instrumento(clave, datos[1], datos[2], datos[3],
                        datos[4], estres, ansiedad,
                        confiable, validez, datos[9]);
                coleccion.agregar(nuevo);
            }
        } catch (IOException e) {
            System.out.println("No se encontró archivo previo o está dañado.");
        }
    }


}
