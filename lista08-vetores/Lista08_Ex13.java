//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex13 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);

        int N = 0;
        
        do 
        {
            System.out.print("Digite o tamanho N do vetor P (1 a 10): ");
            N = scanner.nextInt();
            
            if (N < 1 || N > 10) 
            {
                System.out.println("Valor invalido! N deve ser maior ou igual a 1 e menor ou igual a 10.");
            }
        } 
        while (N < 1 || N > 10);

        int M = 0;
        
        do 
        {
            System.out.print("Digite o tamanho M do vetor Q (1 a 15): ");
            M = scanner.nextInt();
            if (M < 1 || M > 15) 
            {
                System.out.println("Valor invalido! M deve ser maior ou igual a 1 e menor ou igual a 15.");
            }
        } 
        while (M < 1 || M > 15);

        int[] P = new int[N];
        int[] Q = new int[M];
        int[] R = new int[N + M];

        for (int i = 0; i < N; i++) 
        {
            System.out.print("Digite o " + (i + 1) + " elemento de P: ");
            P[i] = scanner.nextInt();
        }

        for (int i = 0; i < M; i++) 
        {
            System.out.print("Digite o " + (i + 1) + " elemento de Q: ");
            Q[i] = scanner.nextInt();
        }

        System.out.print("\nVetor P: ");
        for (int i = 0; i < N; i++) 
        {
            System.out.print(P[i] + " ");
        }

        System.out.print("\nVetor Q: ");
        for (int i = 0; i < M; i++) 
        {
            System.out.print(Q[i] + " ");
        }
        System.out.println();

        for (int i = 0; i < N; i++) 
        {
            R[i] = P[i];
        }

        for (int i = 0; i < M; i++) 
        {
            R[N + i] = Q[i];
        }

        System.out.print("\nVetor R (concatenacao): ");
        for (int i = 0; i < R.length; i++) 
        {
            System.out.print(R[i] + " ");
        }
    }
}
