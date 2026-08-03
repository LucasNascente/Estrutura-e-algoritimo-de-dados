package aula02;

import java.util.Scanner;

public class BuscaExaustiva {
	public static void main(String[] args) {
		// declaração de variaveis
		Scanner leitor = new Scanner(System.in);
		int[] vetor = new int[10000000];
		int parametroPesquisa = 0;
		
		//Construção do Vetor
		for (int i = 0 ; i < vetor.length ; i++) {
			vetor[i] = ((int) (vetor.length * Math.random()));
		}
		//Pesquisas
		do { 
			System.out.print("Digite um parâmetro de pesquisa: ");
			parametroPesquisa = leitor.nextInt();
			
			for (int i = 0 ; i < vetor.length ; i++) {
				if (parametroPesquisa == vetor[i]) {
					System.out.println("ACHEI PORRA !!! Na posição " + i);
					break;
				}
			}
		} while (parametroPesquisa != -1);
		
		leitor.close();
	}
}
