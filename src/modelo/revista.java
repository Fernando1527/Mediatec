package modelo;

public class revista extends materialescrito {
    private String periodicidad;
    private String fecha;

    public revista(String codigo, String titulo, int unidades,
                   String editorial, String periodicidad, String fecha) {

        super(codigo, titulo, unidades, editorial);
        this.periodicidad = periodicidad;
        this.fecha = fecha;
    }
}