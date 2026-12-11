package torneo;

public class Jugadores {

	private String nombre;
	private int edad=0;
	private int puntuacionObtenida=0;


	public Jugadores(String nombre, int edad, int puntuacionObtenida) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.puntuacionObtenida = puntuacionObtenida;
	}


	@Override
	public String toString() {
		return "Jugador [nombre=" + nombre + ", edad=" + edad + ", puntuacionObtenida=" + puntuacionObtenida + "]";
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


	public int getPuntuacionObtenida() {
		return puntuacionObtenida;
	}


	public void setPuntuacionObtenida(int puntuacionObtenida) {
		this.puntuacionObtenida = puntuacionObtenida;
	}


	public int sumarPuntos(int puntuacionObtenida) {
		this.puntuacionObtenida+= puntuacionObtenida;
		return this.puntuacionObtenida;
	}

}
