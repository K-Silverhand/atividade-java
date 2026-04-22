package main;

import java.util.Scanner;
import java.util.Locale;

public class atv04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner entrada = new Scanner(System.in);
		entrada.useLocale(Locale.US);
		
	double n1, n2, resultado;
	int operacao;
		System.out.print("Escolha o primeiro número: ");
		n1 = entrada.nextDouble();
		System.out.print("Escolha o segundo número: ");
		n2 = entrada.nextDouble();
		System.out.print("Escolha uma operação:\n 1. para a a operação de '+'\n 2. para a operação de '-'\n 3. para a operação de 'x'\n 4. para a operação de '%'\n");
		operacao = entrada.nextInt();
		
		if (operacao == 1) {
			resultado = n1 = n2;
			System.out.printf("O resultado da sua operação é %.2f", resultado);
		} else if (operacao == 2) {
			resultado = n1 - n2;
			System.out.printf("O resultado da sua operação é %.2f", resultado);
		} else if (operacao == 3) {
			resultado = n1 * n2;
			System.out.printf("O resultado da sua operação é %.2f", resultado);
		} else if (operacao == 4) {
			resultado = n1 / n2;
			System.out.printf("O resultado da sua operação é %.2f", resultado);
		} else {
			System.out.printf("Operação inválida.");
		}
		
		entrada.close();
	}

}
