//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex12 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);

        int[] P = new int[10];
        int[] Q = new int[15];
        int[] R = new int[P.length + Q.length];

        for (int i = 0; i < P.length; i++) 
        {
            System.out.print("Digite o " + (i + 1) + " elemento de P: ");
            P[i] = scanner.nextInt();
        }

        for (int i = 0; i < Q.length; i++) 
        {
            System.out.print("Digite o " + (i + 1) + " elemento de Q: ");
            Q[i] = scanner.nextInt();
        }

        System.out.print("\nVetor P: ");
        for (int i = 0; i < P.length; i++) 
        {
            System.out.print(P[i] + " ");
        }

        System.out.print("\nVetor Q: ");
        for (int i = 0; i < Q.length; i++) 
        {
            System.out.print(Q[i] + " ");
        }
        System.out.println();

        for (int i = 0; i < P.length; i++) 
        {
            R[i] = P[i];
        }

        for (int i = 0; i < Q.length; i++) 
        {
            R[P.length + i] = Q[i];
        }

        System.out.print("\nVetor R (concatenacao): ");
        for (int i = 0; i < R.length; i++) 
        {
            System.out.print(R[i] + " ");
        }
        System.out.println();

        scanner.close();
    }
}
