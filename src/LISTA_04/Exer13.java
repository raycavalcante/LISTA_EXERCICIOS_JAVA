package LISTA_04;

import java.util.Scanner;


public class Exer13 {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.print("altura: ");
		double altura = scan.nextDouble();
		
		System.out.print("Sexo (m/f): ");
		char sx = scan.next().toLowerCase().charAt(0);
		
		double pesoIdeal = 0;
		String s = "";
		
		switch(sx) {
		case 'f':
			s = "Feminino";
			pesoIdeal = (61.1*altura) - 44.7;break;
		case 'm':
			s = "Masculino";
			pesoIdeal = (72.7*altura) - 58;break;
			default: System.out.println("Opcao invalida");
		}
		
		System.out.print("Informe seu peso: ");
		double peso = scan.nextDouble();
		
		String msg = "Peso ideal";
		
		if(peso<(pesoIdeal-3)) {
			msg = "Abaixo do peso";
		}else if(peso>(pesoIdeal+3)) {
			msg = "Acima do peso";
		}
		
		System.out.println("---------------------");
		System.out.println("altura: "+altura);
		System.out.println("Sexo: "+s);
		System.out.printf("peso Ideal: %.2f\n",pesoIdeal);
		System.out.println("Peso atual: "+peso);
		System.out.println(msg);

		scan.close();

	}
}
