package reinoMedieval.copy;

import java.util.ArrayList;

import reinoMedieval.Ataque;
import reinoMedieval.Campesino;
import reinoMedieval.Mago;
import reinoMedieval.Personaje;
import reinoMedieval.Soldado;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Usa el metodo de abajo que rellena el array y comprueba si son Mago
		Personaje [] arrayDeTodo= new Personaje [3];
		rellenarArray(arrayDeTodo);

		// Rellenamos nosotros y hacemos sus metodos
		Personaje personaje = new Personaje("Irene", 100, 100000);
		personaje.presentarse();

		Personaje mago= new Mago("Natsu", 100, 100000, 5, Ataque.Hielo);
		mago.presentarse();

		Personaje soldado= new Soldado("Erza", 100, 100000, "Espada Larga", 20);
		soldado.presentarse();
		soldado.recibirDanio(20);

		soldado.metodoSoloPersonaje();
		if (personaje instanceof Soldado) {
			((Soldado)soldado).mejorarArmadura(10);
		}

		Personaje campesino= new Campesino("Irene4", 100, 100000, 5, "Azada");
		campesino.presentarse();
		campesino.play();

		System.out.println("Numero de personajes " + Personaje.getNumeroDePersonajes());

		// array que no necesita tamaño y no tiene null
		// ArrayList
		ArrayList<Personaje> personajeArray = new ArrayList <Personaje> ();
		for (int contador=0; contador<4;contador++) {
			// add es para añadir un elemento al ArrayList
			personajeArray.add(new Campesino("campesino" + contador, 5, 55, 20, "hoz"));
		}
		
		// length es como size en este caso
		// muestra el tamaño del array
		for (int contador=0; contador<personajeArray.size();contador++) {
			personajeArray.get(contador).presentarse();
			System.out.println(personajeArray.size());
		}

		// para eliminar un elemento al ArrayList, no deja huecos
		personajeArray.remove(1);
		for (int contador=0; contador<personajeArray.size();contador++) {
			if (personajeArray.get(contador)!=null) {
				personajeArray.get(contador).presentarse();
			}else {
				System.out.println("es null");
			}
		}
	}

	public static void rellenarArray (Personaje[] arrayDeTodo){
		arrayDeTodo [0]= new Mago("Lucy", 100, 100000, 5, Ataque.Hielo);
		arrayDeTodo [1]= new Soldado("Knight", 100, 100000, "Espada Larga", 20);
		arrayDeTodo[2] = new Campesino("Pepe", 100, 100000, 5, "Azada");

		System.out.println(arrayDeTodo [0] instanceof Mago); // es correcto
		System.out.println(arrayDeTodo [1] instanceof Mago); // es incorrecto

		for(int contador=0; contador<arrayDeTodo.length; contador++) {
			if(arrayDeTodo[contador] !=null && arrayDeTodo[contador] instanceof Mago) {
				arrayDeTodo[contador].presentarse();
			}
		}
	}
}
