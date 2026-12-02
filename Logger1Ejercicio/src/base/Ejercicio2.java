package base;
import java.util.logging.*;
import java.util.IOException;

public class Ejercicio2 {

	public static void main(String[] args) {
		// 1.- Crear instancia Logger
		Logger logger = Logger.getLogger(Ejercicio1.class.getName());

		//2. Evitar duplicado con el logger raiz (desactivar parenthandlers)
		logger.setUseParentHandlers(false);
		
		//3. Crear FileHandler
		FileHandler fileHandler = null;
		
		
		
		
		Calculator calc = new Calculator();
		double r1 = calc.add(3, 4);

		double r4 = calc.sub(7, 4);

		double r2 = calc.mul(5, 2);

		calc.div(10, 0);
	}
}