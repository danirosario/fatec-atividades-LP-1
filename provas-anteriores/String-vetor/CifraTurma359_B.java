import java.util.Scanner;

public class CifraTurma359_B 
{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);

		String origem = "";
		String destino = "";
		String frase = "";
		String alvo = "";

		System.out.print("Digite o nome de origem: ");
		origem = scan.nextLine().toLowerCase().trim();

		System.out.print("Digite o nome de destino: ");
		destino = scan.nextLine().toLowerCase().trim();

		System.out.print("Digite uma frase: ");
		frase = scan.nextLine().toLowerCase().trim();

		alvo = origem + destino;

		boolean encontrada = false;
		int indexAlvo = 0;

		String[] palavras = frase.split("\\s+");

		for (int i = 0; i < palavras.length && !encontrada; i++) 
		{
			String palavra = palavras[i];
			int posLetra = 0;

			while (posLetra < palavra.length() && !Character.isLetter(palavra.charAt(posLetra))) 
			{
				posLetra++;
			}

			if (posLetra < palavra.length()) 
			{
				char inicial = palavra.charAt(posLetra);
				if (inicial == alvo.charAt(indexAlvo)) 
				{
					indexAlvo++;
					if (indexAlvo == alvo.length()) 
					{
						encontrada = true;
					}
				}
			}
		}

		if (encontrada) 
		{
			System.out.println("E uma mensagem cifrada da turma 359-B.");
		} 
		else 
		{
			System.out.println("NAO e uma mensagem cifrada da turma 359-B.");
		}

		scan.close();
	}
}
