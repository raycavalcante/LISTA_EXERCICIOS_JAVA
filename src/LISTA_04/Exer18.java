package LISTA_04;

import java.util.Scanner;

public class Exer18 {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.print("Tamanho do arquivo em (mb): ");
		double mb = scan.nextDouble();
		
		System.out.print("Velocidade: ");
		int v = scan.nextInt();
		
		System.out.println("Tempo de download: "+(mb/v));

		scan.close();

	}
}
