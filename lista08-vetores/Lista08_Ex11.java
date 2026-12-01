// daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex11 
{
    public static void main(String[] args) 
    {
        Scanner leia = new Scanner(System.in);

        int[] QA = new int[5];
        int[] QB = new int[5];
        int[] QC = new int[QA.length + QB.length];

        for (int i = 0; i < QA.length; i++) 
        {
            System.out.print("Digite o " + (i + 1) + " elemento de QA: ");
            QA[i] = leia.nextInt();
        }

        for (int i = 0; i < QB.length; i++) 
        {
            System.out.print("Digite o " + (i + 1) + " elemento de QB: ");
            QB[i] = leia.nextInt();
        }

        System.out.print("\nVetor QA: ");
        for (int i = 0; i < QA.length; i++) 
        {
            System.out.print(QA[i] + " ");
        }

        System.out.print("\nVetor QB: ");
        for (int i = 0; i < QB.length; i++) {
            System.out.print(QB[i] + " ");
        }
        System.out.println();

        for (int i = 0, j = 0; i < QA.length; i++, j += 2) 
        {
            QC[j] = QA[i];
        }

        for (int i = 0, j = 1; i < QB.length; i++, j += 2) 
        {
            QC[j] = QB[i];
        }

        System.out.print("\nVetor QC (intercalacao): ");
        for (int i = 0; i < QC.length; i++) 
        {
            System.out.print(QC[i] + " ");
        }
        System.out.println();
    }
}
