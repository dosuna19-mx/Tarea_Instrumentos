public class Instrumento {
    private int clave;
    private String nombre;
    private String tipo;
    private String forma;
    private String autor;
    private String cita;
    private boolean estres;
    private boolean ansiedad;
    private boolean confiable;
    private boolean validez;

    // Constructor vacio
    public Instrumento(int clave, String nombre, String tipo, String forma, String autor, boolean estres, boolean ansiedad, boolean confiable, boolean validez, String cita) {
        this.clave = clave;
        this.nombre = nombre;
        this.tipo = tipo;
        this.forma = forma;
        this.autor = autor;
        this.estres = estres;
        this.ansiedad = ansiedad;
        this.confiable = confiable;
        this.validez = validez;
        this.cita = cita;
    }

    // Getters
    public int getClave() {
        return clave;
    }
    public String getNombre() {
        return nombre;
    }
    public String getTipo() {
        return tipo;
    }
    public String getForma() {
        return forma;
    }
    public String getAutor() {
        return autor;
    }
    public boolean isEstres() {
        return estres;
    }
    public boolean isAnsiedad() {
        return ansiedad;
    }
    public boolean isConfiable() {
        return confiable;
    }
    public boolean isValidez() {
        return validez;
    }

    public String getCita() {
        return cita;
    }

    // Metodo toString (sobreescrito)
    @Override
    public String toString() {
        return String.format("Clave: %d - Instrumento: %s - Autor: %s (Forma: %s)", clave, nombre, autor, forma);
    }
}
