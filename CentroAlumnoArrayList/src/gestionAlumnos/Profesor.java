package gestionAlumnos;

public class Profesor {
	private int grado;
	private String nombre;
	public Profesor(int grado, String nombre) {
		super();
		this.grado = grado;
		this.nombre = nombre;
	}
	public int getGrado() {
		return grado;
	}
	public void setGrado(int grado) {
		this.grado = grado;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	@Override
	public String toString() {
		return "Profesor [grado=" + grado + ", nombre=" + nombre + "]";
	}
}
