package main;

import java.time.LocalDate;
import java.util.*;

import clases.Cliente;
import clases.Cargo;
import clases.Entrenamiento;
import clases.Trabajador;
import clases.Persona;



public class Principal {

	public static void main(String[] args) {
		//Cliente(String dni, String nombre, LocalDate fechaAlta, HashMap<String, Entrenamiento> entrenamientoH) 

		//Crear el cliente
		Cliente clientePrimero = new Cliente("12345678", "Irene", LocalDate.of(2001, 4, 25));

		//Meter los 3 entrenamientos
		clientePrimero.getEntrenamientoH().put("WOD-100", new Entrenamiento(LocalDate.of(2026, 12, 10), "Sentadillas", 30));
		clientePrimero.getEntrenamientoH().put("WOD-101", new Entrenamiento(LocalDate.of(2026, 12, 12), "Flexiones", 25));
		clientePrimero.getEntrenamientoH().put("WOD-102", new Entrenamiento(LocalDate.of(2026, 12, 14), "Dominadas", 15));

		//Visualizar los datos
		clientePrimero.visualizar();



		Iterator<HashMap.Entry<String,Entrenamiento>> itEntrenamientoH=clientePrimero.getEntrenamientoH().entrySet().iterator();
		while (itEntrenamientoH.hasNext()) {
			HashMap.Entry<String,Entrenamiento> parejaClaveValor = itEntrenamientoH.next();
			String codigoEntrenamiento=parejaClaveValor.getKey();
			Entrenamiento entrenamiento =parejaClaveValor.getValue();

			entrenamiento.setFechaEntrenamiento(entrenamiento.getFechaEntrenamiento().plusDays(1));

		}
		System.out.println(clientePrimero);

		HashMap<String, Entrenamiento> mapa = clientePrimero.getEntrenamientoH();

		System.out.println("***********");

		
		int numero = 200 + mapa.size(); // 100 + 3 = 103
		String codigo = String.format("WOD-%3d", numero); // "WOD-103"
		Entrenamiento nuevoEntrenamiento = new Entrenamiento(LocalDate.of(2026, 12, 16), "Burpees", 20);

		mapa.put(codigo, nuevoEntrenamiento);

		System.out.println(clientePrimero);

		// Sale true cuando la clave (lo que pone WOD-XXX) sean identicas, en este caso tiene /n asi que no serian identicas 
		System.out.println(clientePrimero.getEntrenamientoH().containsKey("WOD-102"));
		
		System.out.println("visualizar HAsMap ordenado convirtiendolo a TreeMap");
		TreeMap<String,Entrenamiento> entrenamientoH = new TreeMap<String,Entrenamiento>(clientePrimero.getEntrenamientoH());
		Iterator<Map.Entry<String,Entrenamiento>> it2EntrenamientoH=clientePrimero.getEntrenamientoH().entrySet().iterator();
		while (it2EntrenamientoH.hasNext()) {
			Map.Entry<String,Entrenamiento> parejaClaveValor = it2EntrenamientoH.next();
			String codigoEntrenamiento=parejaClaveValor.getKey();
			Entrenamiento entrenamiento =parejaClaveValor.getValue();

		//	entrenamiento.setFechaEntrenamiento(entrenamiento.getFechaEntrenamiento().plusDays(1));
			System.out.println(codigoEntrenamiento +" "+ entrenamiento);
			
		}
		
	}
}
