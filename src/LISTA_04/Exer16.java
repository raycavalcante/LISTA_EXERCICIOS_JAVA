package LISTA_04;

import java.util.Scanner;

public class Exer16 {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.print("Tamanho da area a ser pintada: ");
		int area = scan.nextInt();
		
		double tinta = area / 3;
		double qtd_litros = (tinta / 18) * 80;
		
		System.out.printf("Total a pagar: %.2f ",qtd_litros);

		scan.close();

	}

}
