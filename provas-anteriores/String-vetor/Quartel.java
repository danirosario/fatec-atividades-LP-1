import java.util.Random;
import java.util.Scanner;

public class Quartel
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);
        Random random = new Random();

        int[] batalhoes = new int[5];
        int modo = 0;

        do
        {
            System.out.println("\n---- quantidade de soldados ----");
            System.out.println(" 1 - Digitar");
            System.out.println(" 2 - Gerar aleatoriamente");
            
            System.out.print("\nEscolha uma opcao: ");
            modo = scan.nextLine();
            scan.nextLine();


            if (modo != 1 && modo != 2)
            {
                System.out.println("\nOpcao Invalida! Escolha 1 ou 2.");
            }
        } while (modo != 1 && modo != 2);

        // Preenche o vetor de batalhoes (minimo 7, maximo 50)
        for (int i = 0; i < batalhoes.length; i++)
        {
            if (modo == 1)
            {
                int soldados = 0;

                do
                {
                    System.out.print("\nSoldados do batalhao " + (i + 1) + " (7 a 50): ");
                    soldados = scan.nextLine();

                    if (soldados < 7 || soldados > 50)
                    {
                        System.out.println("Valor invalido! A quantidade deve estar entre 7 e 50.");
                    }
                } while (soldados < 7 || soldados > 50);

                batalhoes[i] = soldados;
            }
            else
            {
                batalhoes[i] = 7 + random.nextInt(44);
            }
        }

        String vetor = "";

        for (int i = 0; i < batalhoes.length; i++)
        {
            if (i > 0)
            {
                vetor += ", ";
            }
            vetor += batalhoes[i];
        }
        System.out.println("\nVetor Batalhoes[5]: {" + vetor + "}");

        // Distribuicao de cada batalhao
        for (int b = 0; b < batalhoes.length; b++)
        {
            int total = batalhoes[b];

            // Descobre a quantidade de filas (fila k tem k soldados)
            int qtdFilas = 0;
            int acumulado = 0;

            while (acumulado < total)
            {
                qtdFilas++;
                acumulado += qtdFilas;
            }

            // A ultima fila recebe os soldados restantes
            int ultimaFila = total - (acumulado - qtdFilas);

            // Matriz nao quadratica: cada linha tem um tamanho diferente
            int[][] fila = new int[qtdFilas][];
            int numeroSoldado = 1;

            for (int i = 0; i < qtdFilas; i++)
            {
                int tamanho = i + 1;

                if (i == qtdFilas - 1)
                {
                    tamanho = ultimaFila;
                }

                fila[i] = new int[tamanho];

                for (int j = 0; j < tamanho; j++)
                {
                    fila[i][j] = numeroSoldado;
                    numeroSoldado++;
                }
            }

            // Mostra a matriz
            System.out.println("\nMatriz Fila");
            System.out.println("Batalhao " + (b + 1) + ":");

            for (int i = 0; i < fila.length; i++)
            {
                for (int j = 0; j < fila[i].length; j++)
                {
                    if (j > 0)
                    {
                        System.out.print(" ");
                    }
                    System.out.print(fila[i][j]);
                }
                System.out.println();
            }

            // Resumo do batalhao
            System.out.println("\nSoldados: " + total);
            System.out.println("Qtde Filas: " + qtdFilas);
            System.out.println("Soldados na ultima fila: " + ultimaFila);
        }

        scan.close();
    }
}
