package main;
import java.time.LocalDate;
import java.util.*;

import gestionAlumnos.Alumnos;
import gestionAlumnos.Ciclo;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList <Alumnos> alumnos = new ArrayList <Alumnos>();

		alumnos.add(new Alumnos("nif1","nombre1", LocalDate.of(2001, 04, 25), Ciclo.DAM, false));
		alumnos.add(new Alumnos("nif2","nombre2", null, Ciclo.DAW, true));

		Scanner teclado = new Scanner (System.in);
		int opcion;

		do {
			// las opciones del menu para elegir
			System.out.println("--MENU--");
			System.out.println("1. Opción: Matricular alumno/a/s");
			System.out.println("2. Opción: Listado de alumno/a/s");
			System.out.println("3. Opción: Listado de toda la información disponible de un alumno/a");
			System.out.println("4. Opción: Modificar los datos de un alumno");
			System.out.println("5. Opción: Modificar el  campo repetidor de los alumnos de DAW con una edad determinada");
			System.out.println("6. Opción: Dar de baja a un alumno/a");
			System.out.println("7. Opción: Ordenar");
			System.out.println("8. Opción: Salir del programa");
			System.out.println("Elige una opción: ");
			opcion = teclado.nextInt();
			teclado.nextLine();

			// las diferentes opciones
			switch (opcion) {
			case 1:
				matricular (teclado, alumnos);
				break;
			case 2:
				listado  (teclado, alumnos);
				break;
			case 3:
				listadoTodo (teclado, alumnos);
				break;
			case 4:
				modificarDatos (teclado, alumnos);
				break;
			case 5:
				modificarRepetidor (teclado, alumnos);
				break;
			case 6:
				darBaja (teclado, alumnos);
				break;
			case 7:
				ordenar (teclado, alumnos);
				break;
			}
			
		}
		while (opcion != 8);
		System.out.println("Programa cerrado");
		teclado.close();
	}

	public static void matricular (Scanner teclado, ArrayList <Alumnos> alumnos) {
		String respuesta= "Si";
		do {
			System.out.println("Matricular alumno");
			//Introducimos el nif
			System.out.println("Introducir NIF del alumno");
			String nif=teclado.nextLine();
			int contadorNif=0;
			Ciclo matriculado=null;
			Ciclo nuevo=null;

			for (int i=0; i<alumnos.size();i++) {
				if (alumnos.get(i).getNif().equalsIgnoreCase(nif)) {
					contadorNif++;
					matriculado=alumnos.get(i).getCiclo();
				}	
			}
			// si ya esta matriculado en ambos cursos
			if (contadorNif>=2) {
				System.out.println("Ya esta matriculado en ambos ciclos.");
			} else {
				if (contadorNif==1) {
					if (matriculado==Ciclo.DAM) {
						nuevo=Ciclo.DAW;
					} else {
						nuevo=Ciclo.DAM;
					}
				}

				// si no existe el nif le pregunto 
				//Introducimos el ciclo (enum)

				String ciclo;
				System.out.println("Introducir ciclo del alumno");
				ciclo=teclado.nextLine();

				switch (ciclo.toLowerCase()) {
				case "DAM":
					nuevo = Ciclo.DAM;
					break;
				case "DAW":
					nuevo = Ciclo.DAW;
					break;
				}
			}

			//Introducimos el nombre
			System.out.println("Introducir nombre del alumno");
			String nombre=teclado.nextLine();

			//Introducimos la fecha nacimiento
			// 
			System.out.println("Introducir fecha de nacimiento del alumno (AAAA-MM-DD)");
			LocalDate fechaNacimiento=LocalDate.parse(teclado.nextLine());

			System.out.println("Introducir si el alumno es repetidor (true o false)");
			boolean repetidor=teclado.nextBoolean();
			teclado.nextLine();

			alumnos.add(new Alumnos(nif, nombre, fechaNacimiento, nuevo, repetidor));

			System.out.println("Quieres matricular a otro alumno");
			respuesta=teclado.nextLine();
		} while (respuesta.equalsIgnoreCase("Si"));

	}
	// Mostrar: Listado de alumno/a/s introducidos hasta el momento
	public static void listado (Scanner teclado, ArrayList <Alumnos> alumnos) {
		if (alumnos.isEmpty()) {
			System.out.println("AVISO: No hay alumnos introducidos");
			return;
		} else {
			for (int contador=0; contador<alumnos.size(); contador++) {
				System.out.println(alumnos.get(contador).toString());
			}
		}
	}
	// Mostrar: Listado de toda la información disponible de un alumno/a a partir de su nif.   Mensaje de error si no se encuentra.
	public static void listadoTodo (Scanner teclado, ArrayList <Alumnos> alumnos) {
		if (alumnos.isEmpty()) {
			System.out.println("AVISO: No hay alumnos introducidos");
			return;
		} else {
			System.out.println("Introduce el NIF del alumno: ");
			String nif = teclado.nextLine();
			boolean encontrado = false;

			for (int contador = 0; contador < alumnos.size(); contador++) {
				if (alumnos.get(contador).getNif().equalsIgnoreCase(nif)) {
					System.out.println(alumnos.toString());
					encontrado = true;
				}
			}
			// Mensaje de error si no se encuentra.
			if (!encontrado) {
				System.out.println("ERROR: No se ha encontrado ningún alumno con el NIF " + nif);
			}
		}
	}
	// modificar datos
	public static void modificarDatos (Scanner teclado, ArrayList <Alumnos> alumnos) {
		boolean encontrado = false;
		if (alumnos.isEmpty()) {
			System.out.println("AVISO: No hay alumnos introducidos");
			return;
		} else {
			String nif;
			String nifNuevo;

			System.out.println("Introduce el NIF del alumno para modificar sus datos.");
			nif=teclado.nextLine();
			// Busca el nif 
			for (int contador = 0; contador < alumnos.size(); contador++) {
				if (alumnos.get(contador).getNif().equalsIgnoreCase(nif)) {
					System.out.println("Introduce el nuevo nif");
					nifNuevo=teclado.nextLine();
					encontrado= true;
				}
			}
		}
	}
	public static void modificarRepetidor (Scanner teclado, ArrayList <Alumnos> alumnos) {
		boolean encontrado = false;
		int anio=0;
		if (alumnos.isEmpty()) {
			System.out.println("AVISO: No hay alumnos introducidos");
			return;
		} else {
			System.out.println("Introduce la fecha de nacimiento del alumno para modificar.");
			int fechaNacimiento = teclado.nextInt();

			for (int contador = 0; contador < alumnos.size(); contador++) {
				if (LocalDate.now().getYear()-alumnos.get(contador).getFechaNacimiento().getYear()==anio) {					
					encontrado = true;
				}
				if (anio>=2001) {
					alumnos.get(contador).setRepetidor(!alumnos.get(contador).isRepetidor());	
				}
				if (encontrado=false) {
					return;
				}
			}
		}
	}

	// Es eliminar
	public static void darBaja (Scanner teclado, ArrayList <Alumnos> alumnos) {
		if (alumnos.isEmpty()) {
			System.out.println("AVISO: No hay alumnos introducidos");
			return;
		}
		System.out.println("Introduce un NIF del alumno");
		String nif=teclado.nextLine();
		boolean encontrado=false;

		// crea una copia exacta y al borrar algo en ella se borra en la original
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
	public static void ordenar (Scanner teclado, ArrayList <Alumnos> alumnos) {
		//por ciclo
				// se queda el orden que le pongamos en el enumerado, no tiene que meter el orden 
				// return this.getCiclo().compareTo(otroObjeto.getCiclo());
	}

}
