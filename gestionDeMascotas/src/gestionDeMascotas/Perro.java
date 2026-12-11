package gestionDeMascotas;

public class Perro extends Mascota{

	public Perro(String nombre, int edad, double peso, int nivelDeActividad) {
		super(nombre, edad, peso);
		this.nivelDeActividad = nivelDeActividad;

	}

	private int nivelDeActividad;


	@Override
	public String toString() {
		return "Perro [nivelDeActividad=" + nivelDeActividad + "]";
	}

	public int getNivelDeActividad() {
		return nivelDeActividad;
	}

	public void setNivelDeActividad(int nivelDeActividad) {
		this.nivelDeActividad = nivelDeActividad;
	}

	public double calcularComidaDiaria () {
		double comida = 100 + (2 * nivelDeActividad);
		return comida;
	}

	public boolean necesitaVacuna() {
		if (this.getEdad() < 3) {
			return true;
		} else {
			return false;
		}
	}
}