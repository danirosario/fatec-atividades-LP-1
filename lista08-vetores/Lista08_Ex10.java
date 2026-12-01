// daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex10 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);

        int[] PA = new int[5];
        int[] PB = new int[5];
        int[] PC = new int[PA.length + PB.length];

        for (int i = 0; i < PA.length; i++) 
        {
            System.out.print("Digite o " + (i + 1) + " elemento de PA: ");
            PA[i] = scanner.nextInt();
        }

        for (int i = 0; i < PB.length; i++) 
        {
            System.out.print("Digite o " + (i + 1) + " elemento de PB: ");
            PB[i] = scanner.nextInt();
        }

        System.out.print("\nVetor PA: ");
        for (int i = 0; i < PA.length; i++) 
        {
            System.out.print(PA[i] + " ");
        }

        System.out.print("\nVetor PB: ");
        for (int i = 0; i < PB.length; i++) 
        {
            System.out.print(PB[i] + " ");
        }

        for (int i = 0; i < PA.length; i++) 
        {
            PC[i] = PA[i];
        }

        for (int i = 0; i < PB.length; i++) 
        {
            PC[PA.length + i] = PB[i];
        }

        System.out.print("\nVetor PC (concatenacao): ");
        for (int i = 0; i < PC.length; i++) 
        {
            System.out.print(PC[i] + " ");
        }
        System.out.println();

        scanner.close();
    }
}
