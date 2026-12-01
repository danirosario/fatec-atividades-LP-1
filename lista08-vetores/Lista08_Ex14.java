//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex11 
{
	public static void main (String[] args) 
	{
		Scanner leia = new Scanner ( System.in );
		
		int n = 0, m = 0, tamanho = 7, maior = 0, menor = 0;
		
		n = (int)(Math.random() * tamanho) + 1;
		m = (int)(Math.random() * tamanho) + 1;
		
		System.out.println("Tamanho de A: " + n);
		System.out.println("Tamanho de B: " + m);
		System.out.println("Tamanho de C: " + (n + m) );
		
		int[] a = new int[n];
		int[] b = new int[m];
		int[] c = new int[n + m];
		
		System.out.print("\nVetor A: ");
		
		for ( int i = 0 ; i < a.length ; i++ ) 
		{
			a[i] = (int)(Math.random() * tamanho * 2) + 10;
			System.out.print( a[i] + " ");
		}
		
		System.out.println();
		
		System.out.print("Vetor B: ");
		
		for ( int i = 0 ; i < b.length ; i++ ) 
		{
			b[i] = (int)(Math.random() * tamanho * 2) + 10;
			System.out.print( b[i] + " ");
		}
		
		System.out.println();
		
		
		for ( int i = 0, tA = 0, tB = 0 ; i < c.length ;     ) 
		{
			if ( tA < a.length ) 
			{
				c[i++] = a[tA++];
			}
			
			if ( tB < b.length ) 
			{
				c[i++] = b[tB++];
			}
		}
		
		System.out.print("Vetor C: ");
		
		for ( int i = 0 ; i < c.length ; i++ ) 
		{
			System.out.print( c[i] + " ");
		}
		
		System.out.println();
	}
}


