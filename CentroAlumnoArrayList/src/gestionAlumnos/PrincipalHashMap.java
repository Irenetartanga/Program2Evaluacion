package gestionAlumnos;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ArrayList;

public class PrincipalHashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String,Alumnos> alumnosH = new HashMap<String,Alumnos>();

		Alumnos alumnoPrimero =new Alumnos("12345678","Irene", LocalDate.of(2001, 04, 25), Ciclo.DAM, false);
		Alumnos alumnoSegundo =new Alumnos("87654321","Dani", LocalDate.of(1994, 05, 11), Ciclo.DAM, true);

		alumnosH.put("12345678", alumnoPrimero);
		alumnosH.put("87654321", alumnoSegundo);

		Iterator<HashMap.Entry<String,Alumnos>> itAlumnosH=alumnosH.entrySet().iterator();
		while (itAlumnosH.hasNext()) {
			HashMap.Entry<String,Alumnos> parejaClaveValor = itAlumnosH.next();
			String nif=parejaClaveValor.getKey();
			Alumnos alumno =parejaClaveValor.getValue();
			System.out.println(alumno);
		}
	}
}
