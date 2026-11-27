package LISTA_04;

import java.util.Scanner;

public class Exer07 {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.print("valor do lado: ");
		int l = scan.nextInt();
		
		System.out.println("Area: "+(Math.pow(l, 2)));
		System.out.println("Dobra da area: "+((Math.pow(l, 2) * 2)));

		scan.close();

	}

}
