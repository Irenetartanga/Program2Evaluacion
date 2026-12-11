package gestionDeMascotas;

public class Gato extends Mascota{

	public Gato(String nombre, int edad, double peso, boolean tieneMicrochip) {
		super(nombre, edad, peso);
		this.tieneMicrochip = tieneMicrochip;

		// TODO Auto-generated constructor stub
	}

	private boolean tieneMicrochip;
	

	public double calcularComidaDiaria () {
		double comida = 80;
		if (this.tieneMicrochip==true) {
			comida= comida+20;
		}
		return comida;
	}


	public boolean cortarUnas () {
		if (this.getEdad()>2) {
			return true;
		} else
			return false;
	}


}
