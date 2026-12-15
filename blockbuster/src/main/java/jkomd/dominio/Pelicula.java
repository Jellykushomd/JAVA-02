package jkomd.dominio;

public class Pelicula {
    private String codigo;
    private String titulo;
    private String genero;
    private int anio;
    private double precioAlquiler;
    private int stockDisponible;
    private String estado;

    public Pelicula() {
    }

    public Pelicula(String codigo, String titulo, String genero, int anio, double precioAlquiler, int stockDisponible, String estado) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.genero = genero;
        this.anio = anio;
        this.precioAlquiler = precioAlquiler;
        this.stockDisponible = stockDisponible;
        this.estado = estado;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public double getPrecioAlquiler() { return precioAlquiler; }
    public void setPrecioAlquiler(double precioAlquiler) { this.precioAlquiler = precioAlquiler; }

    public int getStockDisponible() { return stockDisponible; }
    public void setStockDisponible(int stockDisponible) { this.stockDisponible = stockDisponible; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return codigo + " | " + titulo + " (" + anio + ") - " + genero + " | $" + precioAlquiler + " | Stock: " + stockDisponible + " [" + estado + "]";
    }
}
