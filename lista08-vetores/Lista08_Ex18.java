//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex18
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);

        int n = 0;

        do
        {
            System.out.print("\nQuantidade de elementos da sequencia (1 a 15): ");
            n = scan.nextInt();

            if (n < 1 || n > 15)
            {
                System.out.println("Valor invalido! N deve estar entre 1 e 15.");
            }
        } while (n < 1 || n > 15);

        long[] y = new long[n];

        for (int i = 0; i < y.length; i++)
        {
            if (i == 0)
            {
                y[i] = 1;
            }
            else
            {
                y[i] = y[i - 1] * (i + 1);
            }
        }

        System.out.print("\nVetor Y: ");

        for (int i = 0; i < y.length; i++)
        {
            System.out.print(y[i] + " ");
        }
    }
}
