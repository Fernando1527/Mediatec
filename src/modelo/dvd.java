package modelo;

public class dvd extends materialaudiovisual {
    private String director;
    private String genero;

    public dvd(String codigo, String titulo, int unidades, int duracion,
               String director, String genero) {

        super(codigo, titulo, unidades, duracion);
        this.director = director;
        this.genero = genero;
    }
}