package modelo;

public class libro extends materialescrito {
    private String autor;
    private int numPaginas;
    private String isbn;
    private int anio;

    public libro(String codigo, String titulo, int unidades, String editorial,
                 String autor, int numPaginas, String isbn, int anio) {

        super(codigo, titulo, unidades, editorial);
        this.autor = autor;
        this.numPaginas = numPaginas;
        this.isbn = isbn;
        this.anio = anio;
    }
    public String getAutor() {
        return autor;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getAnio() {
        return anio;
    }
}