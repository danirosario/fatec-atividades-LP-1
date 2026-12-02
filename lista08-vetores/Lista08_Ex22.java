import java.util.Scanner;

public class Lista08_Ex22
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);

        int n = 0;
        int max = 0;

        do
        {
            System.out.print("\nQuantidade de posicoes do vetor (1 a 20): ");
            n = scan.nextInt();

            if (n < 1 || n > 20)
            {
                System.out.println("Valor invalido! N deve estar entre 1 e 20.");
            }
        } while (n < 1 || n > 20);

        System.out.print("\nValor maximo permitido para os elementos: ");
        max = scan.nextInt();

        int[] ac = new int[n];

        System.out.println("\nLeitura do vetor AC (" + (n + 1) + " elementos, valores ate " + max + "):");

        for (int i = 0; i < ac.length; i++)
        {
            boolean valido = false;

            do
            {
                System.out.print("AC[" + i + "]: ");
                ac[i] = scan.nextInt();

                if (ac[i] > max)
                {
                    System.out.println("Valor invalido! O elemento deve ser no maximo " + max + ".");
                }
                else
                {
                    valido = true;
                }
            } while (!valido);
        }

        System.out.print("\nVetor AC: ");

        for (int i = 0; i < ac.length; i++)
        {
            System.out.print(ac[i] + " ");
        }
    }
}
