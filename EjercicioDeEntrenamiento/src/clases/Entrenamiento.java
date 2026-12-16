package clases;

import java.time.LocalDate;

public class Entrenamiento {

	private LocalDate fechaEntrenamiento;
	private String nombreEjercicio;
	private int numeroRepeticion;
	
	@Override
	public String toString() {
		return "Entrenamiento [fechaEntrenamiento=" + fechaEntrenamiento + ", nombreEjercicio=" + nombreEjercicio
				+ ", numeroRepeticion=" + numeroRepeticion + "]";
	}
	public LocalDate getFechaEntrenamiento() {
		return fechaEntrenamiento;
	}
	public void setFechaEntrenamiento(LocalDate fechaEntrenamiento) {
		this.fechaEntrenamiento = fechaEntrenamiento;
	}
	public String getNombreEjercicio() {
		return nombreEjercicio;
	}
	public void setNombreEjercicio(String nombreEjercicio) {
		this.nombreEjercicio = nombreEjercicio;
	}
	public int getNumeroRepeticion() {
		return numeroRepeticion;
	}
	public void setNumeroRepeticion(int numeroRepeticion) {
		this.numeroRepeticion = numeroRepeticion;
	}
	public Entrenamiento(LocalDate fechaEntrenamiento, String nombreEjercicio, int numeroRepeticion) {
		super();
		this.fechaEntrenamiento = fechaEntrenamiento;
		this.nombreEjercicio = nombreEjercicio;
		this.numeroRepeticion = numeroRepeticion;
	}
	
	
}
