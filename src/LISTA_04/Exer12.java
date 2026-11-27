package LISTA_04;

import java.util.Scanner;

public class Exer12 {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.print("altura: ");
		double altura = scan.nextDouble();
		
		System.out.println("Peso ideal: "+((72.7*altura)-58));

		scan.close();

	}
}
