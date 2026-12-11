package gestionAlumnos;

import java.time.LocalDate;

public class Alumnos implements Comparable<Alumnos>{

	private String nif;
	private String nombre;
	private LocalDate  fechaNacimiento;
	private Ciclo ciclo;
	private boolean repetidor;
	
	
	public Alumnos(String nif, String nombre, LocalDate fechaNacimiento, Ciclo ciclo, boolean repetidor) {
		super();
		this.nif = nif;
		this.nombre = nombre;
		this.fechaNacimiento = fechaNacimiento;
		this.ciclo = ciclo;
		this.repetidor = repetidor;
	}
	public String getNif() {
		return nif;
	}
	public void setNif(String nif) {
		this.nif = nif;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}
	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
	public Ciclo getCiclo() {
		return ciclo;
	}
	public void setCiclo(Ciclo ciclo) {
		this.ciclo = ciclo;
	}
	public boolean isRepetidor() {
		return repetidor;
	}
	public void setRepetidor(boolean repetidor) {
		this.repetidor = repetidor;
	}
	@Override
	public String toString() {
		return "Alumnos [nif=" + nif + ", nombre=" + nombre + ", fechaNacimiento=" + fechaNacimiento + ", ciclo="
				+ ciclo + ", repetidor=" + repetidor + "]";
	}
	@Override
	// Para comparar dos objetos
	public int compareTo(Alumnos otroObjeto) {
		// TODO Auto-generated method stub
		
		// negativo si es orden alfabetico
		// positivo orden alfabetico al inverso
		// 0 son iguales los elementos
		
		//orden alfabetico 
		//this.nombre.compareToIgnoreCase(otroObjeto.getNombre());
		
		//orden inverso alfabeticamente
		//return otroObjeto.getNombre().compareToIgnoreCase(this.nombre);

		//por años 
		//return otroObjeto.getFechaNacimiento().getYear()-this.getFechaNacimiento().getYear();
		
		//por ciclo
		// se queda el orden que le pongamos en el enumerado, no tiene que meter el orden 
		// return this.getCiclo().compareTo(otroObjeto.getCiclo());
		
		//por boolean
		// ordenar el true o false
		//return Boolean.compare(otroObjeto.repetidor,this.repetidor);
		
		//FALTA ORDENAR POPR CICLO Y LOS QUE SON DEL MISMO CICLO POR NOMBRE
		
		return 0;
	}
	
}
