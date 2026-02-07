import java.util.ArrayList;

public class Coleccion {
    private ArrayList<Instrumento> instrumentos;

    public Coleccion() {
        instrumentos = new ArrayList<>();
    }

    // Metodo para agregar instrumentos
    public void agregar(Instrumento i) {
        instrumentos.add(i);
    }

    // Getter del ArrayList
    public ArrayList<Instrumento> getInstrumentos() {
        return instrumentos;
    }
}
