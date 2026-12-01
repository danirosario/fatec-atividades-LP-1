//daniela de toledo rosario

public class Lista08_Ex11 
{
	public static void main (String[] args) 
	{
		Scanner leia = new Scanner ( System.in );
		
		int n = 0, tamanho = 20, maior = 0, menor = 0;
		
		do 
		{
			
			System.out.print("Entre com o tamanho do vetor: ");
			n = leia.nextInt();
			
			if ( n < 1 || n > tamanho ) 
			{
				
				System.out.println("Erro! Tamanho tem que estar entre 1 e " + 
						tamanho + "...\n\n");
			}
			
		} while ( n < 1 || n > tamanho );
		
		int[] a = new int[n];
		int[] b = new int[n];
		int[] c = new int[n + n];


		
		System.out.print("Vetor A: ");
		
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
		
		
		for ( int i = 0, j = 0 ; i < a.length ; i++, j+=2 ) 
		{
			c[j] = a[i];
		}
		/*
		System.out.print("Vetor C: ");
		
		for ( int i = 0 ; i < c.length ; i++ ) 
		{
			System.out.print( c[i] + " ");
		}
		
		System.out.println();
		*/
		
		for ( int i = 0, j = 1 ; i < b.length ; i++, j+=2 ) 
		{
			c[j] = b[i];
		}
		
		System.out.print("Vetor C: ");
		
		for ( int i = 0 ; i < c.length ; i++ ) 
		{
			System.out.print( c[i] + " ");
		}
		
		System.out.println();
	}
}

