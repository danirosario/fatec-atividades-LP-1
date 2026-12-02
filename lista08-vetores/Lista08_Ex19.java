//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex19
{
	public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);
 
        int[] z = new int[10];

        for (int i = 0; i < z.length; i++)
        {
            System.out.print("Z[" + (i + 1) + "]: ");
            z[i] = scan.nextInt();
        }

        for (int i = 0; i < z.length - 1; i++)
        {
            for (int j = 0; j < z.length - 1 - i; j++)
            {
                if (z[j] > z[j + 1])
                {
                    int aux  = z[j];
                    z[j]     = z[j + 1];
                    z[j + 1] = aux;
                }
            }
        }

        System.out.print("\nVetor Z ordenado: ");
 
        for (int i = 0; i < z.length; i++)
        {
            System.out.print(z[i] + " ");
        }
        System.out.println();
    }
}

