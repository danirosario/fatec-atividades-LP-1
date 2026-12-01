import java.util.Scanner;

public class Lista07_Exercicio28 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);

		String entrada = "";
		int tamanho = 0;
		int metade  = 0;
		
        System.out.print("Digite uma frase ou palavra: ");
        entrada = scanner.nextLine();

        tamanho = entrada.length();
        metade = tamanho / 2;
        
        StringBuilder resultado = new StringBuilder(tamanho);

        for (int i = 0; i < metade; i++) 
        {
            resultado.append(entrada.charAt(i));
            resultado.append(entrada.charAt(tamanho - 1 - i));
        }

        if (tamanho % 2 != 0) 
        {
            resultado.append(entrada.charAt(metade));
        }

        System.out.println("Saída: " + resultado.toString());

        scanner.close();
    }
}
