//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex14
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);

        int[] s = new int[10];
        int[] t = new int[15];
        int[] u = new int[s.length + t.length];

        System.out.println("\nLeitura do vetor S (10 elementos):");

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

        System.out.println("\nLeitura do vetor T (15 elementos):");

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
