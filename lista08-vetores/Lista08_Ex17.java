//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex17
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);

        int n = 0;
        
        do
        {
            System.out.print("\nQuantidade de elementos da sequencia (1 a 20): ");
            n = scan.nextInt();

            if (n < 1 || n > 20)
            {
                System.out.println("Valor invalido! N deve estar entre 1 e 20.");
            }
        } while (n < 1 || n > 20);

        int[] x = new int[n];

        int candidato = 1;

        for (int i = 0; i < x.length; i++)
        {
            boolean ehPrimo;

            do
            {
                candidato++;
                ehPrimo = true;

                for (int d = 2; d * d <= candidato; d++)
                {
                    if (candidato % d == 0)
                    {
                        ehPrimo = false;
                    }
                }
            } while (!ehPrimo);

            x[i] = candidato;
        }

        System.out.print("\nVetor X: ");

        for (int i = 0; i < x.length; i++)
        {
            System.out.print(x[i] + " ");
        }
    }
}
