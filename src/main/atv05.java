package main;

import java.util.Scanner;

public class atv05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner entrada = new Scanner(System.in);
		
		int opcao;
	
		
		while (true) {
			
			System.out.println("\n----All Fods----\n");
			
			System.out.println("----MENU----");
			System.out.println("1. Pizza");
			System.out.println("2. Hambúrguer");
			System.out.println("3. Salada");
			System.out.println("4. Bebida");
			System.out.println("0. Sair");
			
			System.out.print("Por favor, escolha uma opção: ");
			opcao = entrada.nextInt();
			
			switch (opcao) {
			
			case 1:
				System.out.println("\n----Pizza----");
				
				System.out.println("----Kiroshi Melt----");
				System.out.println("Massa impressa em lote industrial, coberta com queijo sintético derretido e fatias de proteína cultivada. Finalizada com um glaze químico levemente adocicado.\n"
						+ "Perfil de sabor: cremoso, salgado, com um leve aftertaste metálico.\n"
						+ "Nota do chef: “Não é natural. Mas quem é hoje em dia?”\n"
						+ "Preço: €29,90");
				break;
				
			case 2:
				System.out.println("\n----Hambúrguer----");
				
				System.out.println("----Arasaka Prime Stack----");
				System.out.println("Disco duplo de carne cultivada em laboratório, pão ultra macio com conservantes de longa duração e molho corporativo secreto.\n"
						+ "Perfil de sabor: intenso, gorduroso e perfeitamente calibrado pra vício alimentar.\n"
						+ "Aviso: consumo frequente pode causar dependência (emocional ou química).\n"
						+ "Preço: €20,90");
				break;
				
			case 3:
				System.out.println("\n----Salada----");
				
				System.out.println("----Biotechnica Green Pack----");
				System.out.println("Mix de folhas hidropônicas cultivadas em torres verticais, com tomates geneticamente otimizados e molho nutritivo enriquecido.\n"
						+ "Perfil de sabor: leve, fresco (até demais), compensado por um molho artificialmente vibrante.\n"
						+ "Status: item premium — “comida de quem ainda tenta viver saudável.”\n"
						+ "Preço: €39,90");
				break;
				
			case 4:
				System.out.println("\n----Bebida----");
				
				System.out.println("----NiCola Ion Burst----");
				System.out.println("Não confunda com Coca-Cola, somos melhores que ela! (seja pro bem ou pro mal), gaseificado com compostos sintéticos e enriquecido com estimulantes leves. Servido sempre gelado, com brilho artificial característico.\n"
						+ "Perfil de sabor: doce agressivo, com toque cítrico químico e leve sensação elétrica na língua.\n"
						+ "Nota do chef: “Saboreie o amor!!!“\n"
						+ "Preço:  €20,77");
				break;
				
			case 0:
				System.out.println("Saindo...");
				entrada.close();
				return;
				
			 default:
		            System.out.println("Opção inválida!");
				
			}
			
			
		}	
	
		
	}

}
