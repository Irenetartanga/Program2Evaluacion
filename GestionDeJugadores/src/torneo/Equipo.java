package torneo;

import java.util.ArrayList;

public class Equipo {

	private String nombre;
	private String videojuego;
	private ArrayList<Jugadores>jugadores;

	public Equipo(String nombre, String videojuego, ArrayList<Jugadores> jugadores) {
		super();
		this.nombre = nombre;
		this.videojuego = videojuego;
		jugadores = jugadores;
	}

	@Override
	public String toString() {
		return "Equipo [nombre=" + nombre + ", videojuego=" + videojuego + ", Jugadores=" + jugadores + "]";
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getVideojuego() {
		return videojuego;
	}

	public void setVideojuego(String videojuego) {
		this.videojuego = videojuego;
	}

	public ArrayList<Jugadores> getJugadores() {
		return jugadores;
	}

	public void setJugadores(ArrayList<Jugadores> jugadores) {
		jugadores = jugadores;
	}

	public void agregarJugador(Jugadores jugador) {
		jugadores.add(jugador);

	}
}
