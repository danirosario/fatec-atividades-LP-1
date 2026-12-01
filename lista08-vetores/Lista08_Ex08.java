//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex08 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        
        int[] F = new int[5];
        
        int somaImpares = 0;
        boolean encontrouImpar = false;

        for (int i = 0; i < F.length; i++) 
        {
            System.out.print("Digite o " + (i + 1) + " elemento: ");
            F[i] = scanner.nextInt();
        }

        for (int i = 0; i < F.length; i++) 
        {
            if (F[i] % 2 != 0) 
            {
                somaImpares += F[i];
                encontrouImpar = true;
            }
        }

        if (encontrouImpar) 
        {
            System.out.println("Soma dos elementos impares: " + somaImpares);
        } 
        else 
        {
            System.out.println("O vetor nao possui nenhum elemento impar.");
        }
    }
}
