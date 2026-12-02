//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex20
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);

        int[] aa = new int[10];

        for (int i = 0; i < aa.length; i++)
        {
            System.out.print("AA[" + (i + 1) +"]: ");
            aa[i] = scan.nextInt();
        }

        for (int i = 0; i < aa.length - 1; i++)
        {
            for (int j = 0; j < aa.length - 1 - i; j++)
            {
                if (aa[j] < aa[j + 1])
                {
                    int aux = aa[j];
                    aa[j] = aa[j + 1];
                    aa[j + 1] = aux;
                }
            }
        }

        System.out.print("\nVetor AA ordenado (decrescente): ");

        for (int i = 0; i < aa.length; i++)
        {
            System.out.print(aa[i] + " ");
        }
    }
}
