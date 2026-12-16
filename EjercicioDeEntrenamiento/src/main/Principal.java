package main;

import java.time.LocalDate;
import java.util.*;

import clases.*;

public class Principal {

	public static void main(String[] args) {
		//Cliente(String dni, String nombre, LocalDate fechaAlta, HashMap<String, Entrenamiento> entrenamientoH) 

		//Crear el cliente
		Cliente clientePrimero = new Cliente("12345678", "Irene", LocalDate.of(2001, 4, 25));

		//Meter los 3 entrenamientos
		clientePrimero.getEntrenamientoH().put("\nWOD-100", new Entrenamiento(LocalDate.of(2026, 12, 10), "Sentadillas", 30));
		clientePrimero.getEntrenamientoH().put("\nWOD-101", new Entrenamiento(LocalDate.of(2026, 12, 12), "Flexiones", 25));
		clientePrimero.getEntrenamientoH().put("\nWOD-102", new Entrenamiento(LocalDate.of(2026, 12, 14), "Dominadas", 15));

		//Visualizar los datos
		clientePrimero.visualizar();

	}
}
