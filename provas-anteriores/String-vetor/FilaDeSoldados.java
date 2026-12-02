import java.util.Scanner;

public class FilaDeSoldados 
{
    public static void main(String[] args) 
    {
        Scanner scan = new Scanner(System.in);

        System.out.print("Soldados: ");
        int qntSoldados = scan.nextInt();

        int[] soldados = new int[qntSoldados];
        
        for (int i = 0; i < qntSoldados; i++) 
        {
            soldados[i] = i + 1;
        }

        int capacidadeFila = 1;
        int naFilaAtual    = 0;
        int qtdFilas       = 1;

        for (int i = 0; i < qntSoldados; i++) 
        {
            System.out.print(soldados[i] + (naFilaAtual + 1 < capacidadeFila && i + 1 < qntSoldados ? " " : ""));
            naFilaAtual++;

            if (naFilaAtual == capacidadeFila && i + 1 < qntSoldados) 
            {
                System.out.println();
                capacidadeFila++;
                naFilaAtual = 0;
                qtdFilas++;
            }
        }
        System.out.println();

		System.out.println("\nSoldados: " + qntSoldados);
        System.out.println("Qtde Filas: " + qtdFilas);
        System.out.println("Soldados na ultima fila: " + naFilaAtual);

        scan.close();
    }
}
