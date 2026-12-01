//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex07
{
	public static void main (String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		
		int n = 0, tamanho = 20, maior = 0, menor = 0;

		do
		{
			System.out.print("Entre com o tamanho do vetor: ");
			n = scan.nextInt();
			
			if( n < 1 || n > tamanho )
			{
				System.out.println("\nERRO! O valor precisa estar entre 1 e " + tamanho + "!");
			}
		}
		while (n < 1 || n > tamanho);
		
		int[] a = new int[n];
		
		System.out.println("\nEntre com os valores do primeiro vetor: ");
		
		for(int i = 0; i < a.length; i++)
		{
			System.out.print("Elemento " + (i + 1) + ": ");
			a[i] = scan.nextInt();
		}
		
		System.out.println("\nMaior e Menor: ");
		
		maior = a[0];
		menor = a[0];
		
		for(int i = 0; i < a.length; i++)
		{
			if (a[i] > maior)
			{
				maior = a[i];
			}
			
			if (a[i] < menor)
			{
				menor = a[i];
			}
		}
		System.out.println("Maior: " + maior);
		System.out.println("Menor: " + menor);
	}
}
