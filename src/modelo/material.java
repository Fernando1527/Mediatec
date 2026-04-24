package modelo;

public abstract class material {
    protected String codigo;
    protected String titulo;
    protected int unidades;

    public material(String codigo, String titulo, int unidades) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.unidades = unidades;
    }

    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public int getUnidades() { return unidades; }

    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setUnidades(int unidades) { this.unidades = unidades; }
}