package LISTA_04;

import java.util.Scanner;

public class Exer04 {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.print("1º Nota: ");
		double n1 = scan.nextDouble();
		
		System.out.print("2º Nota: ");
		double n2 = scan.nextDouble();
		
		System.out.print("3º Nota: ");
		double n3 = scan.nextDouble();
		
		System.out.print("4º Nota: ");
		double n4 = scan.nextDouble();
		
		System.out.println("Media = "+((n1+n2+n3+n4)/4));

		scan.close();

	}
}
