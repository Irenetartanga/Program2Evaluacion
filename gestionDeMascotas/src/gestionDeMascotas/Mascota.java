package gestionDeMascotas;

public class Mascota {
	private String nombre;
	private int edad;
	private double peso;

	public Mascota(String nombre, int edad, double peso) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.peso = peso;
	}
	@Override
	public String toString() {
		return "Mascotas [nombre=" + nombre + ", edad=" + edad + ", peso=" + peso + "]";
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public double getPeso() {
		return peso;
	}
	public void setPeso(double peso) {
		this.peso = peso;
	}

	public double calcularComidaDiaria () {
		double comida=100;
		return comida;
	}
	public void cumplirAnios() {
		this.edad++;
	}
}


