//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex04 
{	
	public static void main (String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		
		int n = 0;
		
		do
		{
			System.out.print("Entre com o tamanho do vetor: ");
			n = scan.nextInt();
			
			if( n < 1 || n > 20 )
			{
				System.out.println("\nERRO! O valor precisa estar entre 1 e 20!");
			}
		}
		while (n < 1 || n > 20);

		int[] c = new int[n];
		
		System.out.println("Entre com os valores do vetor C: ");
		
		for(int i = 0; i < c.length; i++)
		{
			System.out.print("Elemento " + (i + 1) + ": ");
			c[i] = scan.nextInt();
		}
		
		System.out.println("\nOs elementos digitados foram: ");
		
		for(int i = 0; i < c.length; i++)
		{
			System.out.print(c[i] + " ");
		}
		
	}
}

