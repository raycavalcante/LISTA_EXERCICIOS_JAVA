package LISTA_04;

import java.util.Scanner;

public class Exer15 {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.print("Ganha por hora: ");
		double ganho = scan.nextDouble();
		
		System.out.print("Horas trabalhadas: ");
		int horas = scan.nextInt();
		
		double sb = ganho * horas;
		double inss = sb* 0.08;
		double si = sb * 0.05;
		double ir = sb * 0.11;
		double sl = sb - (inss+si+ir);
		
		System.out.println("+ Salario Bruto: R$"+sb+" - IR (11%): R$"+(sb-ir)+" - INSS");
		System.out.println("(8%): R$"+(sb-(ir+inss))+" - Sindicato (5%) : R$"+(sb-(inss+ir+si))+" = Salario");
		System.out.print("Liquido: R$"+(sb-(inss+ir+si)));
		
		scan.close();

	}

}
