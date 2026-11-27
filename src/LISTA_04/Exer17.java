package LISTA_04;

import java.util.Scanner;

public class Exer17 {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.print("Tamanho da area a ser pintada: ");
		int area = scan.nextInt();
		
		int litros18 = (area / 6) * 80;
		int litros3 = (area/6)*25;
		
		System.out.println("Latas de 18 Pagar: "+litros18);
		System.out.println("Latas de 3.5 pagar: "+litros3);
		

		scan.close();

	}
}
