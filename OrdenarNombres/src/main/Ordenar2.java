package main;

import java.util.ArrayList;
import java.util.Collections;

public class Ordenar2 {

	public static void main(String[] args) {
		ArrayList<String> nombresAlumnos = new ArrayList<String>();
		nombresAlumnos.add("Pepe");
		nombresAlumnos.add("Alba");
		nombresAlumnos.add("Aratz");

		// Mostrar lista original
		for (String nombre : nombresAlumnos) {
			System.out.println(nombre);
		}

		// Ordenar de la A a la Z
		Collections.sort(nombresAlumnos);
		System.out.println("Ordenado A-Z: " + nombresAlumnos);

		// Para ordenar a la inversa (de la Z a la A)
		Collections.sort(nombresAlumnos, Collections.reverseOrder());
		System.out.println("Ordenado Z-A: " + nombresAlumnos);
	}
}
