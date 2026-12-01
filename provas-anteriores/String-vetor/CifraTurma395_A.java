import java.util.Scanner;

public class CifraTurma395_A
{	
	public static void main (String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		
		String origem  = "";
		String destino = "";
		String frase   = "";
		String alvo    = "";
		
		boolean encontrada = alvo.isEmpty();
		int indexAlvo = 0;
		
		System.out.print("Digite o nome de origem: ");
		origem = scan.nextLine().toLowerCase().trim();
		
		System.out.print("Digite o nome de destino: ");
		destino = scan.nextLine().toLowerCase().trim();
		
		System.out.print("Digite uma frase: ");
		frase = scan.nextLine().toLowerCase();
		
		alvo = origem + destino;
		
		for(int i = 0; i < frase.length() && !encontrada; i++)
		{
			if(frase.charAt(i) == alvo.charAt(indexAlvo))
			{
				indexAlvo++;
				if(indexAlvo == alvo.length())
				{
					encontrada = true;
				}
			}
		}
		if (encontrada) 
		{
            System.out.println("E uma mensagem cifrada da turma 359-A.");
        } 
        else 
        {
            System.out.println("NAO e uma mensagem cifrada da turma 359-A.");
        }
	}
}

