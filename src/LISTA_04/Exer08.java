package LISTA_04;

import java.util.Scanner;

public class Exer08 {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.print("ganha por hora: ");
		double ganho = scan.nextDouble();
		
		System.out.println("Horas trabalhadas: ");
		int horas = scan.nextInt();
		
		System.out.println("Seu salario este mes e: "+(ganho*horas));

		scan.close();

	}

}
