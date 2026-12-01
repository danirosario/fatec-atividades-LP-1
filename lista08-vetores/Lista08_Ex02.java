//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex02 
{	
	public static void main (String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		
		int[] b = new int[15];
		
		System.out.println("Entre com os valores do vetor B: ");
		
		for(int i = 0; i < b.length; i++)
		{
			System.out.print("Elemento " + (i + 1) + ": ");
			b[i] = scan.nextInt();
		}
		
		System.out.println("\nOs elementos digitados em ordem invertida: ");
		
		for(int i = b.length - 1; i >= 0 ; i--)
		{
			System.out.print(b[i] + " ");
		}
	}
}

