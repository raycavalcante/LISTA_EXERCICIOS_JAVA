package LISTA_04;

import java.util.Scanner;

public class Exer14 {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.print("kilo do peixe: ");
		double kl = scan.nextDouble();
		
		
		if(kl>50) {
			System.out.println("Multa: "+((kl-50)*4));
		}else {
			System.out.println("Sem multa: 0.00");
		}

		scan.close();

	}
}
