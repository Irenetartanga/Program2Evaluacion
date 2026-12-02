package base;
import java.util.logging.*;

public class MainLoggerBasic {

	public static void main(String[] args) {

		Calculator calc = new Calculator();
		double r1 = calc.add(3, 4);

		double r4 = calc.sub(7, 4);

		double r2 = calc.mul(5, 2);

		calc.div(10, 0);
	}
}