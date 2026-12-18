package clases;

import java.time.LocalDate;
import java.util.*;

public class ClienteTreeMap extends Persona{

	@Override
	public String toString() {
		return "Cliente [fechaAlta=" + fechaAlta + ", entrenamientoH=" + entrenamientoH + "]";
	}
	public LocalDate getFechaAlta() {
		return fechaAlta;
	}
	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}
	public TreeMap<String, Entrenamiento> getEntrenamientoH() {
		return entrenamientoH;
	}
	public void setEntrenamientoH(TreeMap<String, Entrenamiento> entrenamientoH) {
		this.entrenamientoH = entrenamientoH;
	}
	public ClienteTreeMap(String dni, String nombre, LocalDate fechaAlta) {
		super(dni, nombre);
		this.fechaAlta = fechaAlta;
	}
	private LocalDate fechaAlta;
	private TreeMap<String,Entrenamiento> entrenamientoH = new TreeMap<String,Entrenamiento>();
	@Override
	public void visualizar() {
		// TODO Auto-generated method stub
		System.out.println("DNI: " + getDni() + "  Nombre: " + getNombre() + " Fecha Alta: " + fechaAlta);
		System.out.println("Entrenamientos: " + entrenamientoH);
	}

}
