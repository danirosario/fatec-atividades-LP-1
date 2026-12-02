//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex23 {

	public static void main (String[] args) {

		Scanner scan = new Scanner(System.in);

		int tamanho   = 0;
		int elementos = 0;
		int aux       = 0;

		System.out.print("Insira o tamanho do vetor: ");
		tamanho = scan.nextInt();

		int[] AD = new int[tamanho];

		for(int i = 0; i < tamanho; i++) {
			System.out.print("Insira o " + (i + 1) + " elemento do vetor AD: ");
			elementos = scan.nextInt();

			AD[i] = elementos;
		}

		for(int i = 0; i < tamanho - 1; i++) {
			for(int j = i + 1; j < tamanho; j++) {
				if(AD[i] % 2 == 0 && AD[j] % 2 == 0) {
					if(AD[i] > AD[j]) {
						aux   = AD[i];
						AD[i] = AD[j];
						AD[j] = aux;
					}
				}
			}
		}

		System.out.println("Vetor AD ordenado:");
		for(int i = 0; i < tamanho; i++) {
			System.out.print(AD[i] + " ");
		}

		scan.close();
	}
}
