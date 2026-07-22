package logica;

public class Libro {
    private int idLibro;
    private String titulo;
    private String autor;
    private String categoria;
    private int stock;

    public Libro() {
    }

    public Libro(int idLibro, String titulo, String autor, String categoria, int stock) {
        this.idLibro = idLibro;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.stock = stock;
    }

    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public boolean disponible() {
        return stock > 0;
    }

    public void prestar() {
        if (stock > 0) {
            stock--;
        }
    }

    public void devolver() {
        stock++;
    }

    @Override
    public String toString() {
        return titulo + " - " + autor;
    }
}

