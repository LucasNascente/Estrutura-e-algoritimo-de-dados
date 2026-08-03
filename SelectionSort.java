package aula02;

import java.util.Scanner;

public class SelectionSort {
	public static void main(String[] args) {
		// declaração de variaveis
		Scanner leitor = new Scanner(System.in);
		int[] vetor = new int[7];
		
		//entrada de dados
		for (int i = 0 ; i < vetor.length ; i++) {
			System.out.print("Digite o Valor do índice " + i + ": ");
		}
		leitor.close();
		// Processamento
		for (int i = 0 ; i < (vetor.length - 1); i++) { //primeiro ao penultimo
			for (int j = (i + 1) ; j < vetor.length ; j++) { // proximo ao ultimo
				if (vetor[i] > vetor[j]) {
					int temp = vetor[i];
					vetor[i] = vetor[j];
					vetor[j] = temp;
				}
				
			}
			
		}
		//Saída de Dados
		for (int i = 0 ; i < vetor.length ; i++) {
			System.out.println(vetor[i]);
		}
	}
}
