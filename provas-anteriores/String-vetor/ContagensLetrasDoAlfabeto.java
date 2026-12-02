import java.util.Scanner;

public class ContagensLetrasDoAlfabeto
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);

        System.out.print("\nInsira uma frase: ");
        String frase = scan.nextLine().toLowerCase();

        int[] contagem = new int[26];

        for (int i = 0; i < frase.length(); i++)
        {
            char c = frase.charAt(i);

            if (c >= 'a' && c <= 'z')
            {
                contagem[c - 'a']++;
            }
        }

        System.out.println("\nOcorrencias:");

        for (int i = 0; i < contagem.length; i++)
        {
            if (contagem[i] > 0)
            {
                char letra = (char) ('a' + i);
                System.out.println("\t" + letra + ": " + contagem[i]);
            }
        }

        scan.close();
    }
}
