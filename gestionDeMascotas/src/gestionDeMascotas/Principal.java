package gestionDeMascotas;
import java.util.ArrayList;
public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Mascota> listaMascotas = new ArrayList<>();

		listaMascotas.add(new Perro("Inu", 5, 20, 5));
		listaMascotas.add(new Perro("Rex", 1, 18.5, 2));

		listaMascotas.add(new Gato("Neko", 1, 18, true));
		listaMascotas.add(new Gato("Murphy", 5, 20, false));

		double comidaTotal = 0;

		for (Mascota Mascotas : listaMascotas) {
			Mascotas.cumplirAnios();
			comidaTotal += Mascotas.calcularComidaDiaria();
		}
		System.out.println(comidaTotal);

		int perrosVacuna = 0;
		int gatosUnas = 0;
		for (int contador = 0; contador < listaMascotas.size(); contador++) {
			Mascota Mascotas = listaMascotas.get(contador);

			if (Mascotas instanceof Perro) {
				Perro Perros = (Perro) Mascotas; 
				if (Perros.necesitaVacuna()) {
					perrosVacuna++;
				}
			} else if (Mascotas instanceof Gato) {
				Gato Gatos = (Gato) Mascotas; 
				if (Gatos.cortarUnas()) {
					gatosUnas++;
				}
			}
		}

		System.out.println(perrosVacuna);
		System.out.println(gatosUnas);
	}
}
