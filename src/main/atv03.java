package main;

import java.util.Scanner;
import java.util.Locale;

public class atv03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		entrada.useLocale(Locale.US);
		
		double altura, peso;
		
		System.out.print("Qual sua altura em metros? (ex: 1.70): ");
		altura = entrada.nextDouble();
		System.out.print("Qual seu peso em quilogramasw (ex: 60.5): ");
		peso = entrada.nextDouble();
		
		double imc = peso/(altura * altura);
		
		if (imc < 16) {
			System.out.printf("Seu IMC é de %.2f, sendo magreza grave.", imc);
		} else if (imc >= 16 && imc < 17) {
			System.out.printf("Seu IMC é de %.2f, sendo magreza moderada.", imc);
		} else if (imc >= 17 && imc < 18.5) {
			System.out.printf("Seu IMC é de %.2f, sendo magreza leve.", imc);
		} else if (imc >= 18.5 && imc < 25) {
			System.out.printf("Seu IMC é de %.2f, sendo saudável.", imc);
		} else if (imc >= 25 && imc < 30) {
			System.out.printf("Seu IMC é de %.2f, sendo sobrepeso.", imc);
		} else if (imc >= 30 && imc < 35) {
			System.out.printf("Seu IMC é de %.2f, sendo obesidade grau I.", imc);
		} else if (imc >= 35 && imc < 40) {
			System.out.printf("Seu IMC é de %.2f, sendo obesidade grau II.", imc);
		} else {
			System.out.printf("Seu IMC é de %.2f, sendo obesidade grau III.", imc);
		}
		
		entrada.close();

	}

}
