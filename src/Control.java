import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class Control {
    private Coleccion coleccion;
    ArrayList<Instrumento> listaInstrumentos;

    public Control(Coleccion coleccion) {
        this.coleccion = coleccion;
    }

    // Consultas

    public ArrayList<Instrumento> consultarAutor(String autor) {
        listaInstrumentos = new ArrayList<>();
        listaInstrumentos = coleccion.getInstrumentos().stream()
                .filter(s -> s.getAutor().equals(autor))
                .collect(Collectors.toCollection(ArrayList::new));
        return listaInstrumentos;
    }

    public ArrayList<Instrumento> consultarTipo(String tipo) {
        listaInstrumentos = new ArrayList<>();
        listaInstrumentos = coleccion.getInstrumentos().stream()
                .filter(s -> s.getTipo().equals(tipo))
                .collect(Collectors.toCollection(ArrayList::new));
        return listaInstrumentos;
    }

    public ArrayList<Instrumento> consultarForma(String forma) {
        listaInstrumentos = new ArrayList<>();
        listaInstrumentos = coleccion.getInstrumentos().stream()
                .filter(s -> s.getForma().equals(forma))
                .collect(Collectors.toCollection(ArrayList::new));
        return listaInstrumentos;
    }

    public ArrayList<Instrumento> consultarCondicion(String condicion) {
        listaInstrumentos = new ArrayList<>();
        listaInstrumentos = (ArrayList<Instrumento>) coleccion.getInstrumentos().stream()
                .filter(i -> (condicion.equals("estres") && i.isEstres()) ||
                (condicion.equals("ansiedad") && i.isAnsiedad()))
                .collect(Collectors.toList());
        return listaInstrumentos;
    }

    public ArrayList<Instrumento> consultarCondicionEvaluado(String condicion) {
        listaInstrumentos = new ArrayList<>();
        listaInstrumentos = (ArrayList<Instrumento>) coleccion.getInstrumentos().stream()
                .filter(i -> ((condicion.equals("estres") && i.isEstres()) ||
                        (condicion.equals("ansiedad") && i.isAnsiedad()) && i.isValidez()))
                .collect(Collectors.toList());
        return listaInstrumentos;
    }

    // Ordenar ArrayList

    public ArrayList<Instrumento> ordenarPorClave() {
        listaInstrumentos = new ArrayList<>();
        listaInstrumentos = coleccion.getInstrumentos().stream()
                .sorted(Comparator.comparing(Instrumento::getClave))
                .collect(Collectors.toCollection(ArrayList::new));
        return listaInstrumentos;
    }

    public ArrayList<Instrumento> ordenarPorAutor() {
        listaInstrumentos = new ArrayList<>();
        listaInstrumentos = coleccion.getInstrumentos().stream()
                .sorted().collect(Collectors.toCollection(ArrayList::new));
        return listaInstrumentos;
    }

    // Eliminar por la clave

    public void eliminarPorClave(int clave) {
        coleccion.getInstrumentos().removeIf(i -> i.getClave() == clave);
    }
}
