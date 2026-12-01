//daniela de toledo rosario

import java.util.Scanner;

public class Lista07_Exercicio27 
{	
	public static void main (String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		
		String entrada1 = "";
		String entrada2 = "";
		String saida    = "";
		
		System.out.print("Entre com a primeira palavra: ");
		entrada1 = scan.nextLine();
		
		System.out.print("Entre com a segunda palavra: ");
		entrada2 = scan.nextLine();
		
		if(entrada1.length() != entrada2.length())
		{
			System.out.println("Erro! Entradas de tamanhos diferentes.");
		}
		else
		{
			for(int i = 0; i < entrada1.length(); i++)
			{
				char e1 = entrada1.charAt(i);
				char e2 = entrada2.charAt(i);
				
				saida += "" + e1 + e2;
			}
			System.out.println(saida);
		}
	}
}

