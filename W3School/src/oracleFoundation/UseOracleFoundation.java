package oracleFoundation;

import java.nio.file.Paths;

public class UseOracleFoundation {
	public static void main(String[] args) {
//		exercice2_1();
//		exercice3_1();
//		exercice4_1();
//		exercice5_1();
//		var path = Paths.get("C:", "..",".","..").normalize();

//		System.out.println(path.getNameCount() + ":" + path.getName(0).toString().length());
		char c = 'a';
		int a = c;
		System.out.println(a);
	}

	private static void exercice5_1() {
		// IF ELSE
		// WHILE ,DO WHILE
		// SWITCH CASE: DEFAULT

		int i = 0;
		while (i < 10) {
			i++;

		}

		do {
			i--;
		} while (i > 0);

		System.out.println("out");

		for (int j = 0; j < 10; j++) {
			// DO something with an array for example
		}

		double[] values = new double[] { 12.3, 23.4, 34.5, 45.6, 56.7, 6 };
		double sum = 0;
		for (double value : values) {
			if (value == 23.4)
				continue;
			sum += value;
			if (sum > 50)
				break;
		}
		// Continue to pass to the next iteration

		// Break the loops and continue the code
		System.out.println(sum);

		// Nested for loops permits to do 2 dimentionnal Array

		String u = "lb";
		double v = 32;
		String notes = "Measurment details";
		String unit;
		double value;

		if (u.equals("lb")) { // Could just be done with an ternary operator
			notes += "Converted from lb t kg";
			value = v * 0.4535;
			unit = "kg";
		} else {
			notes += "No conversion needed";
			value = v;
		}

		if (i > 0) {

		} else if (v > 0) {

		}

		// case x-> is the new version and don't need a break;
		// case X: needs a break to not execute every other cases
		// default is optional

		int x = 20, y = 2;

		switch (x + y) { // cases can be int, String, char, Enums etc.
		case 3, 56:
			break;
		case 42:
			break;
		case 22:
			break;
		default:
		}
		double content = switch (x + y) {
		case 3 -> 12;
		case 22 -> 33;
		default -> 0;
		};
		
		int v1 = 12;
		double content2 = switch(x+y) {
		case 3 : yield v1;
		case 22 : yield v1;
		default : yield 0;
		};
		
		
		

	}

	private static void exercice4_1() {
		// ARRAY
		double[] values;
		double values_moche[]; // C'est pas parce que ça marche qu'on doit le faire

		values = new double[4];

		values[1] = 12.5;

		double[] values2 = { 22.1, 18.9, 42.7 };

		values = new double[] { 22.1, 17.09, 42.7 };
		// Lengths is automatically found by java
		// If some values are null you cant invoke an operation on it
		// Out of range exception if you try to open an array at a too big index
		int val = values.length; // It's a variable and not a method of the Array class
		String[] IMPERIAL_UNITS = new String[3];

		String v = IMPERIAL_UNITS[2];
		// Will be an error in the code because v will be Null, it will execute
		IMPERIAL_UNITS = new String[] { "ft", "lb", "f" };

		IMPERIAL_UNITS[2] = IMPERIAL_UNITS[2].toUpperCase();

		// IMPERIAL_UNITS[3] // WIll create an exception on execution, OOB

		String[] SI_UNITS = { "s", "m", "kg", "A", "K", "mol", "cd" };

		String[] notes = new String[] { "Is it cold?", "Is it heavy?", "Is it long?" };

		var values_units = new double[] { 124.45, 432.4, 65.3 };
		String[] units = new String[] { SI_UNITS[3].toUpperCase(), IMPERIAL_UNITS[0], "fb" };

		final double ft2m = 0.3048;
		final double lb2kg = 0.4536;

		values[1] = values[1] * ft2m;

		values[2] *= lb2kg;

		System.out.println(notes[0] + "\t" + values_units[0] + " " + units[0]);

	}

	// STRING MANIPULATION
	private static void exercice3_1() {
		String t1 = "Hi my name is Stain";
		String t2 = new String("hi"); // Enlèves des optimisations de mémoire interne à JAVA

		int t3 = t1.indexOf("i"); // A non value returns as -1.
		String t4 = t1.substring(t3, 7);
		String t5 = t2.concat(t4);

		System.out.println(t3);
		System.out.println(t4);
		System.out.println(t5.toUpperCase());

		// Utilisation des classes wrapper pour appeler les fonctions nécessaire.

		char c1 = 3;

		c1 = Character.toUpperCase(c1);

		String n1 = "Is it cold?", n2 = "Is it heavy?", n3 = "Is it long?";

		double v1 = 142.7, v2 = 12.52, v3 = 36.9;

		String u1 = "k", u2 = "kg", u3 = "s";

		String m1 = n1 + "\t" + v1 + " " + u1;

		System.out.println(m1);

		final double ABSOLUTE_ZERO = -459.67;

		String m2 = n2 + "\t" + v2 + " " + u2;
		String m3 = n3 + "\t" + v3 + " " + u3;

		System.out.println(m2.indexOf(" ")); // We can do a while with taking the new index as an offset
		System.out.println(m2.indexOf("\t"));

		String textValue = m1.substring(12, 17); // 12 and 17 is taken from the 3rd space found in the exercice, hard
													// coded

		System.out.println(textValue);

		String m4 = m1.substring(0, 12).toUpperCase();

		int counter = 0;

		String totalReport = //
				(++counter) + " " + m1 + "\n" + //
						(++counter) + " " + m2 + "\n" + //
						(++counter) + " " + m3 + "\n";
		System.out.println(totalReport);
	}

	private static void exercice2_1() {
		int counter = 0;
		char unit = 'F';
		double c2k = 273.15;
		final double ABSOLUTE_ZERO = -459.67;
		double temp1 = 0;

		temp1 = (temp1 == 0) ? ABSOLUTE_ZERO : temp1;

		// convert to kelvin
		temp1 = (temp1 - 32) * 5 / 9 + c2k;
		counter++;

		boolean isSI = (unit != 'F');

		double temp2 = -42.79;

		temp2 = (unit == 'F') ? ((temp2 - 32) * 5 / 9 + c2k) : temp2;

		counter++;

		double temp3 = 281.46, temp4 = temp3 + 20.7;

		counter++;
		++counter;
		temp3 -= 97.54;

		double sum = ((temp1++) + temp2 + temp3 + temp4) / counter; // We add one to temp1 one after the math is done

		sum = ((++temp1) + temp2 + temp3 + temp4) / counter;

		sum = Math.round(sum);
		System.out.println(sum);

		System.out.println(counter);

	}
}
