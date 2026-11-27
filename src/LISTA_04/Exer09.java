package LISTA_04;

import java.util.Scanner;

public class Exer09 {
	
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.print("temperatura em fahrenheit: ");
		double f = scan.nextDouble();
		
		System.out.println("Temperaruta em Celsuis: "+(5*(f-32)/9));

		scan.close();

	}

}
