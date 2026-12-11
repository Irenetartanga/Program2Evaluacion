package torneo;
import java.util.ArrayList;
import java.util.*;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner (System.in);

		//Crear equipo
		ArrayList<Equipo>equipo=new ArrayList <Equipo>();

		Equipo equipo1 =new Equipo("Equipo A", "Minecraft", null);
		equipo1.agregarJugador(new Jugadores("Irene", 100,50));
		equipo1.agregarJugador(new Jugadores("Etxahun", 90,50));
		equipo1.agregarJugador(new Jugadores("Maider", 50,30));

		// Lista todo
		for (int contadorequipo=0; contadorequipo>equipo.size();contadorequipo++) {
			equipo.get(contadorequipo).toString();
			for (int contadorjugador=0; contadorjugador<equipo.get(contadorequipo).getJugadores().size();contadorjugador++) {

			}
		}

		// Sumar puntos
		System.out.println("Introduce el nombre del equipo");
		String nombreEquipo=teclado.nextLine();

		System.out.println("Introduce el nombre del jugador");
		String nombreJugador=teclado.nextLine();
		
		



		// Buscar jugadores
		System.out.println("mete nombre equipo");
		String nombre=teclado.nextLine();

		for(int contadorequipo=0; contadorequipo<equipo.size(); contadorequipo++) {	
			if(nombre.equalsIgnoreCase(equipo.get(contadorequipo).getNombre())) {
				System.out.println("mete nom");
				String nomJg=teclado.nextLine();

				for(int contadorjugador=0; contadorjugador<equipo.get(contadorequipo).getJugadores().size(); contadorjugador++) {
					if(nomJg.equalsIgnoreCase(equipo.get(contadorequipo).getJugadores().get(contadorjugador).getNombre())) {
						System.out.println("sumar");
						int suma=Integer.parseInt(teclado.nextLine());
						equipo.get(contadorequipo).getJugadores().get(contadorjugador).sumarPuntos(suma);
					}
				}
			}
		}

		
		
	}
}
