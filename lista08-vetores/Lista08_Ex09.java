//daniela de toledo rosario

import java.util.Scanner;

public class Lista08_Ex09 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        
        int[] G = new int[5];
        int qtdPares = 0;

        for (int i = 0; i < G.length; i++) 
        {
            System.out.print("Digite o " + (i + 1) + " elemento de G: ");
            G[i] = scanner.nextInt();
            
            if (G[i] % 2 == 0) 
            {
                qtdPares++;
            }
        }

        if (qtdPares == 0) 
        {
            System.out.println("O vetor G nao possui nenhum elemento par. Encerrando o programa.");
            return;
        }

        int[] H = new int[qtdPares];
        int indiceH = 0;
        
        for (int i = 0; i < G.length; i++) 
        {
            if (G[i] % 2 == 0) 
            {
                H[indiceH] = G[i];
                indiceH++;
            }
        }

        System.out.print("Vetor H (elementos pares): ");
        
        for (int i = 0; i < H.length; i++) 
        {
            System.out.print(H[i] + " ");
        }
        System.out.println();

        scanner.close();
    }
}
