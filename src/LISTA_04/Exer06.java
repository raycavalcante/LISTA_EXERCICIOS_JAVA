package LISTA_04;

import java.util.Scanner;

public class Exer06 {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.print("raio: ");
		double r = scan.nextDouble();
		
		System.out.println("Area: "+(Math.PI * Math.pow(r, 2)));

		scan.close();

	}

}
