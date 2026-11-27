package LISTA_04;

import java.util.Scanner;

public class Exer10 {
		public static void main(String[] args) {

			Scanner scan = new Scanner(System.in);

			System.out.print("temperatura em Celsius: ");
			double c = scan.nextDouble();
			
			System.out.println("Fahrenheit: "+(5/(c-32)*9));

			scan.close();

		}

}
