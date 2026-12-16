package base;


import java.util.logging.*;
import java.io.IOException;


public class Ejercicio3 {


		public static void main(String[] args) {
			//1. crear instancia logger
			Logger logger = Logger.getLogger(Ejercicio3.class.getName());


			//2. evitar duplicado con el logger raiz, desactivo las caracteristicas que tendria la libreria para utilizar la mia
			logger.setUseParentHandlers(false);


			//3. crear consoleHandler es file
			FileHandler fileHandler= null;
			try
			{
				fileHandler= new FileHandler("./log/ficheroLog.html" , true);
				fileHandler.setLevel(Level.ALL);
				fileHandler.setFormatter(new HTMLFormatter()); // aqui ponemos la clase del formato para usar ese
				logger.addHandler(fileHandler);				
				
			}catch(IOException e){
				System.err.println("No se pudo crear el fichero de log: " + e.getMessage());
				return;
			}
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