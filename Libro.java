package Actividad7_Orellana;

public class Libro {

	private String titulo;
	private String autor;
	private int codigo;
	private int ejemplares;
    private boolean prestamo;
    private boolean devolucion; 
	
	
	// contructor vacio
	
    public Libro() {

	}

	// Constructor con parametros
	public Libro(String titulo, String autor, int codigo, int ejemplares) {
		this.titulo = titulo.toUpperCase();
		this.autor = autor;
		this.codigo = codigo;
		this.ejemplares = ejemplares;
	}

	// Constructor copia
	public Libro(Libro p) {
		this.titulo = p.titulo.toUpperCase();
		this.autor = p.autor;
		this.codigo = p.codigo;
		this.ejemplares = p.ejemplares;

	}

	// Getters y Setters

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

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public int getEjemplares() {
		return ejemplares;
	}

	public void setEjemplares(int ejemplares) {
		this.ejemplares = ejemplares;
	}

	// PRESTAMO

	public boolean prestamo() {

	    if (this.ejemplares > 0) {
	        this.ejemplares--;
	        return true;
	    }

	    return false;
	    
	}
	
	public void devolucion() {
 System.out.println("Se ha devuelto");
		this.ejemplares++;
	}

    public void mostrarDatos() {

        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Codigo: " + codigo);
        System.out.println("Ejemplares disponibles: " + ejemplares);
        System.out.println("---------------------------");

    }
	
}