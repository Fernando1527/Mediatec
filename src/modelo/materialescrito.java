package modelo;

public abstract class materialescrito extends material {
    protected String editorial;

    public materialescrito(String codigo, String titulo, int unidades, String editorial) {
        super(codigo, titulo, unidades);
        this.editorial = editorial;
    }
    public String getEditorial() {
        return editorial;
    }
}