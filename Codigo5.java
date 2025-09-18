
//import de java.util
import java.util.Scanner;

public class Codigo5 {

	// metodo main
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		// system.in
		System.out.print("Introduzca un número: ");
		// uso de comillas dobles
		String ni = s.nextLine();
		String c = ni;

		int afo = 0;
		int noAfo = 0;

		int niInt = Integer.parseInt(ni); // convierte el String en un entero para poder hacer uso de los operadores aritmeticos
		while (niInt > 0) {
			int digito = niInt % 10;
			if (digito == 3 || digito == 7 || digito == 8 || digito == 9) {
				afo++;
			} else {
				noAfo++;
			}
			niInt /= 10;
		} // else

		if (afo > noAfo) {
			System.out.println("El " + c + " es un número afortunado.");
		} else {
			System.out.println("El " + c + " no es un número afortunado.");
		} // else

		s.close();
		//cierra scanner
	}// class

}// class