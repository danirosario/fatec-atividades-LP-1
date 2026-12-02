//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex16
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

        int[] v = new int[n];

        for (int i = 0; i < v.length; i++)
        {
            if (i < 2)
            {
                v[i] = 1;
            }
            else
            {
                v[i] = v[i - 1] + v[i - 2];
            }
        }
        
        System.out.print("\nVetor V: ");

        for (int i = 0; i < v.length; i++)
        {
            System.out.print(v[i] + " ");
        }
        System.out.println();
    }
}
