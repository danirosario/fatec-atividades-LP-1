//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex15
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);

        int n = 0;
        int m = 0;

        do
        {
            System.out.print("\nQuantidade de elementos de S (1 a 10): ");
            n = scan.nextInt();

            if (n < 1 || n > 10)
            {
                System.out.println("Valor invalido! N deve estar entre 1 e 10.");
            }
        } while (n < 1 || n > 10);

        do
        {
            System.out.print("\nQuantidade de elementos de T (1 a 15): ");
            m = scan.nextInt();

            if (m < 1 || m > 15)
            {
                System.out.println("Valor invalido! M deve estar entre 1 e 15.");
            }
        } while (m < 1 || m > 15);

        int[] s = new int[n];
        int[] t = new int[m];
        int[] u = new int[n + m];

        System.out.println("\nLeitura do vetor S (" + n + " elementos):");

        for (int i = 0; i < s.length; i++)
        {
            System.out.print("S[" + i + "]: ");
            s[i] = scan.nextInt();
        }

        System.out.print("\nVetor S: ");

        for (int i = 0; i < s.length; i++)
        {
            System.out.print(s[i] + " ");
        }
        System.out.println();

        System.out.println("\nLeitura do vetor T (" + m + " elementos):");

        for (int i = 0; i < t.length; i++)
        {
            System.out.print("T[" + i + "]: ");
            t[i] = scan.nextInt();
        }

        System.out.print("\nVetor T: ");

        for (int i = 0; i < t.length; i++)
        {
            System.out.print(t[i] + " ");
        }
        System.out.println();

        int posS = 0;
        int posT = 0;
        int posU = 0;

        while (posU < u.length)
        {
            if (posS < s.length)
            {
                u[posU] = s[posS];
                posU++;
                posS++;
            }

            if (posT < t.length)
            {
                u[posU] = t[posT];
                posU++;
                posT++;
            }
        }

        System.out.print("\nVetor U: ");

        for (int i = 0; i < u.length; i++)
        {
            System.out.print(u[i] + " ");
        }
        System.out.println();
    }
}
