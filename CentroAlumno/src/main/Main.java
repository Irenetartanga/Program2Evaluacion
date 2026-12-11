package main;
import java.util.*;

import gestionAlumnos.Alumnos;
import gestionAlumnos.Ciclo;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList <Alumnos> alumnos = new ArrayList <Alumnos>();

		alumnos.add(new Alumnos("nif1","nombre1", null, Ciclo.DAM, false));
		alumnos.add(new Alumnos("nif2","nombre2", null, Ciclo.DAW, true));

		Scanner teclado = new Scanner (System.in);

		int opcion;
		int numeroAlumno=0;

		//Alumnos [] alumno= new Alumnos;

		do {
			// las opciones del menu para elegir
			System.out.println("--MENU--");
			System.out.println("1. Opción: Matricular alumno/a/s");
			System.out.println("2. Opción: Listado de alumno/a/s");
			System.out.println("3. Opción: Listado de toda la información disponible de un alumno/a");
			System.out.println("4. Opción: Modificar los datos de un alumno");
			System.out.println("5. Opción: Modificar el  campo repetidor de los alumnos de DAW con una edad determinada");
			System.out.println("6. Opción: Dar de baja a un alumno/a");
			System.out.println("7. Opción: Salir del programa");
			System.out.println("Elige una opción: ");
			opcion = teclado.nextInt();
			teclado.nextLine();

			// las diferentes opciones
			switch (opcion) {
			case 1:
				Matricular (teclado, alumnos, numeroAlumno);
				break;
			case 2:
				Listado  (teclado, alumnos, numeroAlumno);
				break;
			case 3:
				ListadoTodo (teclado, alumnos, numeroAlumno);
				break;
			case 4:
				ModificarDatos (teclado, alumnos, numeroAlumno);
				break;
			case 5:
				ModificarRepetidor (teclado, alumnos, numeroAlumno);
				break;
			case 6:
				DarBaja (teclado, alumnos);
				break;
			}
		}
		while (opcion != 7);
		System.out.println("Programa cerrado");
		teclado.close();
	}

	public static void Matricular (Scanner teclado, ArrayList <Alumnos> alumnos, int numeroAlumno) {

		System.out.println("Matricular alumno");
		//Introducimos el nif
		System.out.println("Introducir NIF del alumno");
		String nif=teclado.nextLine();

		//Introducimos el nombre
		System.out.println("Introducir nombre del alumno");
		String nombre=teclado.nextLine();

		//Introducimos la fecha nacimiento
		System.out.println("Introducir fecha de nacimiento del alumno");
		String fechaNacimiento=teclado.nextLine();

		//Introducimos el ciclo (enum)
		Ciclo cicloEnum = null;
		String ciclo;
		System.out.println("Introducir ciclo del alumno");
		ciclo=teclado.nextLine();

		switch (ciclo.toUpperCase()) {
		case "DAM":
			cicloEnum = Ciclo.DAM;
			break;
		case "DAW":
			cicloEnum = Ciclo.DAW;
			break;
		}
		
		alumnos.add(new Alumnos(nif, nombre, null, cicloEnum, false));
	}
	// Mostrar: Listado de alumno/a/s introducidos hasta el momento
	public static void Listado (Scanner teclado, ArrayList <Alumnos> alumnos, int numeroAlumno) {
		for (int contador=0; contador<alumnos.size(); contador++) {
			//me muestra la lista cuando sea distinta a null
			if (alumnos.get(contador)!=null) {
				System.out.println(alumnos.get(contador).toString());
			}
		}
	}
	// Mostrar: Listado de toda la información disponible de un alumno/a a partir de su nif.   Mensaje de error si no se encuentra.
	public static void ListadoTodo (Scanner teclado, ArrayList <Alumnos> alumnos, int numeroAlumno) {
		System.out.print("Introduce el NIF del alumno: ");
		String respuestanif = teclado.nextLine();
		boolean encontrado = false;
		for (int contador = 0; contador < alumnos.size(); contador++) {
			if (alumnos.get(contador) != null && alumnos.get(contador).getNif().equalsIgnoreCase(respuestanif)) {
				System.out.println(alumnos.get(contador).toString());
				encontrado = true;
				break;
			}
		}
		// Mensaje de error si no se encuentra.
		if (!encontrado) {
			System.out.println("Error: No se ha encontrado ningún alumno con el NIF " + respuestanif);
		}
	}
	// modificar datos
	public static void ModificarDatos (Scanner teclado, ArrayList <Alumnos> alumnos, int numeroAlumno) {
		String nifModificar;

		System.out.println("Introduce el NIF del alumno para modificar sus datos.");
		nifModificar = teclado.nextLine();

	}
	// ni idea
	public static void ModificarRepetidor (Scanner teclado, ArrayList <Alumnos> alumnos, int numeroAlumno) {
	
	
	}
	
	// Es eliminar?
	public static void DarBaja (Scanner teclado, ArrayList <Alumnos> alumnos) {
		if (alumnos.isEmpty()) {
			System.out.println("AVISO: No hay alumnos introducidos");
			return;
		}
		System.out.println("Introduce un NIF del alumno");
		String nif=teclado.nextLine();
		boolean encontrado=false;
		
		ListIterator<Alumnos> itAlumnos=alumnos.listIterator();
		while (itAlumnos.hasNext()){
			Alumnos alumno=itAlumnos.next();

			if(alumno.getNif().equalsIgnoreCase(nif)) {
				encontrado=true;
				itAlumnos.remove();
			}
		}
		if (encontrado==false) {
			System.out.println("ERROR: No existe ningun alumno con ese NIF");
			return;
		}
		for (Alumnos alumno:alumnos) {
			System.out.println("Lista tras borrado" + alumno.toString());
		}
	}
}
