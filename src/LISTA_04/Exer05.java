package LISTA_04;

import java.util.Scanner;

public class Exer05 {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.print("quantidade em metros: ");
		double mt = scan.nextDouble();
		
		
		System.out.println("quantidade em cm: "+(mt*100)+" cm");

		scan.close();

	}

}
