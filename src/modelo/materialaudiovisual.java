package modelo;

public abstract class materialaudiovisual extends material {
    protected int duracion;
    public materialaudiovisual(String codigo, String titulo, int unidades, int duracion) {
        super(codigo, titulo, unidades);
        this.duracion = duracion;
    }
}