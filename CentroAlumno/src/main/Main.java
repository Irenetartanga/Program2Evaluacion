package main;
import java.util.Scanner;
import gestionAlumnos.Alumnos;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner (System.in);

		int opcion;
		int numeroAlumno=0;

		Alumnos [] alumno= new Alumnos [3];

		do {
			// las opciones del menu para elegir
			System.out.print("--MENU--");
			System.out.println("1. Opción: Matricular alumno/a/s");
			System.out.println("2. Opción: Listado de alumno/a/s");
			System.out.println("3. Opción: Listado de toda la información disponible de un alumno/a");
			System.out.println("4. Opción: Modificar los datos de un alumno");
			System.out.println("5. Opción: Modificar el  campo repetidor de los alumnos de DAW con una edad determinada");
			System.out.println("6. Opción: Dar de baja a un alumno/a");
			System.out.println("7. Opción: Salir del programa");
			System.out.print("Elige una opción: ");
			opcion = teclado.nextInt();
			teclado.nextLine();

			// las diferentes opciones
			switch (opcion) {
			case 1:
				Matricular (teclado, alumno, numeroAlumno);
				break;
			case 2:
				Listado  (teclado, alumno, numeroAlumno);
				break;
			case 3:
				ListadoTodo (teclado, alumno, numeroAlumno);
				break;
			case 4:
				ModificarDatos (teclado, alumno, numeroAlumno);
				break;
			case 5:
				ModificarRepetidor (teclado, alumno, numeroAlumno);
				break;
			case 6:
				DarBaja (teclado, alumno, numeroAlumno);
				break;
			}
		}
		while (opcion != 7);
		System.out.println("Programa cerrado");
		teclado.close();
	}

	public static void Matricular (Scanner teclado, Alumnos [] alumno, int numeroAlumno) {

	}

	public static void Listado (Scanner teclado, Alumnos [] alumno, int numeroAlumno) {

	}

	public static void ListadoTodo (Scanner teclado, Alumnos [] alumno, int numeroAlumno) {

	}

	public static void ModificarDatos (Scanner teclado, Alumnos [] alumno, int numeroAlumno) {

	}

	public static void ModificarRepetidor (Scanner teclado, Alumnos [] alumno, int numeroAlumno) {

	}

	public static void DarBaja (Scanner teclado, Alumnos [] alumno, int numeroAlumno) {

	}
}


