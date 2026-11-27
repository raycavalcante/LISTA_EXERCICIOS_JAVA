package LISTA_04;

import java.util.Scanner;

public class Exer11 {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.println("digite 2 numeros reais e 1 inteiro: ");
		
		int n1 = scan.nextInt();
		int n2 = scan.nextInt();
		
		double n3 = scan.nextDouble();
		
		System.out.println("Produto: "+((n1*2)*(n2/2)));
		System.out.println("soma: "+((n1*3)+3));
		System.out.println("cubo: "+(Math.pow(n3, 3)));

		scan.close();

	}
}
