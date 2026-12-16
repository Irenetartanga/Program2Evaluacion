package gestionAlumnos;

import java.util.*;

public class PrincipalProfesorHashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Crear el HashMap
		HashMap<String,Profesor> profesoresH = new HashMap<>();

		//Hacer dos cosas dentro del HashMap
		Profesor profesorPrimero =new Profesor(1,"Irene");
		Profesor profesorSegundo =new Profesor(2,"Maider");
		Profesor profesorTercero =new Profesor(3,null);
		Profesor profesorCuarto =null;
		Profesor profesorQuinto =new Profesor(4,"Irene");

		//Le creamos el enlace
		profesoresH.put("Irene", profesorPrimero);
		profesoresH.put("Maider", profesorSegundo);
		profesoresH.put(null, profesorTercero);
		profesoresH.put("Gloria", profesorCuarto);
		profesoresH.put("Irene", profesorQuinto);

		System.out.println(profesoresH.isEmpty());
		System.out.println(profesoresH.size());


		Iterator<Map.Entry<String, Profesor>> itProfesoresH = profesoresH.entrySet().iterator();
		while(itProfesoresH.hasNext()) {
			Map.Entry<String, Profesor> nombreProfesor=itProfesoresH.next();
			String nombre=nombreProfesor.getKey();
			Profesor profesor=nombreProfesor.getValue();
			//Si es el profesor null
			if (profesor!=null)
				profesor.setGrado(profesor.getGrado()+100);
			System.out.println("******************\n" + profesor);
			itProfesoresH.remove();
		}
		
		Iterator<Map.Entry<String, Profesor>> itProfesoresH2 = profesoresH.entrySet().iterator();
		while(itProfesoresH2.hasNext()) {
			Map.Entry<String, Profesor> nombreProfesor=itProfesoresH2.next();
			String nombre=nombreProfesor.getKey();
			Profesor profesor=nombreProfesor.getValue();

		}
	}
}
