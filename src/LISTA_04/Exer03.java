package LISTA_04;

import java.util.Scanner;

public class Exer03 {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.print("1º numero: ");
		int n1 = scan.nextInt();
		
		System.out.print("2º numero: ");
		int n2 = scan.nextInt();
		
		System.out.println("Soma: "+(n2+n1));

		scan.close();

	}

}
