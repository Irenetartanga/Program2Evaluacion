package ordenar;

import java.util.ArrayList;
import java.util.Collections;

public class OrdenarNombres {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList <String> nombresAlumnos = new ArrayList <String>();
		nombresAlumnos.add("Pepe");
		nombresAlumnos.add("Alba");
		nombresAlumnos.add("Aratz");
		
		for (String nombre:nombresAlumnos)
			System.out.println(nombresAlumnos);
		
		Collections.sort(nombresAlumnos);
		
		
		
	}

}
