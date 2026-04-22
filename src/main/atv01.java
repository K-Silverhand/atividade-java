package main;

import java.util.Scanner;

public class atv01 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Qual seu nome: ");
		String nome = entrada.nextLine();
		
		System.out.print("Qual seu salário (ex: 1621,00): ");
		double salario = entrada.nextDouble();
		
		System.out.print("Quantos anos na empresa: ");
		double anos = entrada.nextDouble();
		
		double aumento;
		
		if (anos >= 5) {
			aumento = 1.05;
		} else {
			aumento = 1.013;
		}
		
		double novoSalario = salario * aumento;
		double bonus = novoSalario - salario;
		
		System.out.printf(
			"Olá, %s%nSeu salário atual é %.2f\nSeu bônus é de %.2f%nSeu novo salário é %.2f%nSeu tempo de serviço é de %.1f anos%n",
			nome, salario, bonus, novoSalario, anos
		);
		
		entrada.close();
	}
}