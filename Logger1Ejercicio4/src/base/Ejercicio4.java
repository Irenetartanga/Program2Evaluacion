package base;


import java.util.logging.*;
import java.io.FileInputStream;
import java.io.IOException;


public class Ejercicio4 {


		public static void main(String[] args) {
			// 1. Cargar la configuracion desde el archivo logging.popierties
			try (FileInputStream fis = new FileInputStream("propierties/propiedades.propiesties")){
				LogManager.getLogManager().readConfiguration(fis);	
				
			}catch(IOException e){
				System.err.println("No se pudo crear el fichero de log: " + e.getMessage());
			}
			//2.Crear instancia logger
			Logger logger = Logger.getLogger(Ejercicio4.class.getName());
			
			//4. Defino el nivel del logger
			logger.setLevel(Level.ALL);
		
			//5. defino los mensajes
			logger.info("iniciando el programa");
			Calculator calc = new Calculator();
			logger.info("suma de 3 mas 4");
			double r1 = calc.add(3, 4);
			logger.info("resultado suma" + r1);


			logger.info("Resta 7 menos 4");
			double r4 = calc.sub(7, 4);
			logger.info("Resultado resta" + r4);


			logger.info("Multiplicacion de 5 por 2");
			double r2 = calc.mul(5, 2);
			logger.info("Resultado multiplicacion" + r2);


			try {
				calc.div(10, 0);
			}catch (ArithmeticException e) { //si no me se el error pongo solo exception e
				logger.severe("Error de division: " + e.getMessage());
			}
			logger.info("Programa finalizado");
		}
	}