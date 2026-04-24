package modelo;

public class cd extends materialaudiovisual {
    private String artista;
    private String genero;
    private int numCanciones;

    public cd(String codigo, String titulo, int unidades, int duracion,
              String artista, String genero, int numCanciones) {

        super(codigo, titulo, unidades, duracion);
        this.artista = artista;
        this.genero = genero;
        this.numCanciones = numCanciones;
    }
}