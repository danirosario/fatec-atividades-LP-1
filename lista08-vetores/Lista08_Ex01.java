//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex01 
{	
	public static void main (String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		
		int[] a = new int[15];
		
		System.out.println("Entre com os valores do vetor A: ");
		
		for(int i = 0; i < a.length; i++)
		{
			System.out.print("Elemento " + (i + 1) + ": ");
			a[i] = scan.nextInt();
		}
		
		System.out.println("\nOs elementos digitados foram: ");
		
		for(int i = 0; i < a.length; i++)
		{
			System.out.print(a[i] + " ");
		}
	}
}

