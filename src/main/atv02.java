package main;

import java.util.Scanner;

public class atv02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner numeros = new Scanner(System.in);
		
		double n1, n2, n3;
		
		do {
			System.out.print("Digite o primeiro número: ");
			n1 = numeros.nextDouble();
			
			System.out.print("Digite o segundo número: ");
			n2 = numeros.nextDouble();
			
			System.out.print("Digite o terceiro número: ");
			n3 = numeros.nextDouble();
			
			  if (!((n1 + n2) > n3 && (n2 + n3) > n1 && (n1 + n3) > n2)) {
	                System.out.println("Não forma um triângulo, tente novamente.\n");
			  }
			
		} while (!((n1+n2)>n3 && (n2+n3)>n1 && (n1+n3)>n2));
			
		if (n1==n2 && n2==n3) {
			System.out.println("Forma um triângulo equilatero");
		} else if (n1==n2 || n2==n3 || n1==n3) {
			System.out.println("Forma um triângulo isósceles");
		} else {
			System.out.println("Forma um triângulo escaleno");
		}
		 numeros.close();
		}
		
		}
	





