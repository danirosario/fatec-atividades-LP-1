//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex05 
{
	public static void main (String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		
		int n = 0, tamanho = 15;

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
		int[] b = new int[n];
		int[] s = new int[n];
		
		System.out.println("\nEntre com os valores do primeiro vetor: ");
		
		for(int i = 0; i < a.length; i++)
		{
			System.out.print("Elemento " + (i + 1) + ": ");
			a[i] = scan.nextInt();
		}
		
		System.out.println("\nEntre com os valores do segundo vetor: ");
		
		for(int i = 0; i < b.length; i++)
		{
			System.out.print("Elemento " + (i + 1) + ": ");
			b[i] = scan.nextInt();
			
			s[i] = a[i] + b[i];
		}
		
		for(int i = 0; i < b.length; i++)
		{
			System.out.print("\nSoma: " + s[i]);
		}
	}
}
