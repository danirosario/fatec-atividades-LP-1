//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex21
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);

        int[] ab = new int[10];

        System.out.println("\nLeitura do vetor AB (10 elementos):");

        for (int i = 0; i < ab.length; i++)
        {
            System.out.print("AB[" + i + "]: ");
            ab[i] = scan.nextInt();
        }

        for (int i = 0; i < ab.length; i++)
        {
            if (ab[i] % 2 != 0)
            {
                ab[i] = ab[i] * 2;
            }
        }

        System.out.print("\nVetor AB resultante: ");

        for (int i = 0; i < ab.length; i++)
        {
            System.out.print(ab[i] + " ");
        }
    }
}
