import java.util.Scanner;

public class SequenciaParImparFibonacciPrimos
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);

        int n = 0;

        do
        {
            System.out.print("\nQuantidade de termos (1 a 90): ");

            n = scan.nextInt();

            if (n < 1 || n > 90)
            {
                System.out.println("Valor invalido! Digite um numero entre 1 e 90.");
            }
        } while (n < 1 || n > 90);

        double resultado = 0;
        String sequencia = "K = ";

        long fibAnterior = 0;
        long fibAtual    = 1;
        long primo       = 1;

        for (int i = 1; i <= n; i++)
        {
            long par   = 2L * i;          // 2, 4, 6, 8, ...
            long impar = 2L * i - 1;      // 1, 3, 5, 7, ...
            long fib   = fibAtual;        // 1, 1, 2, 3, 5, ...

            // Proximo numero primo: 2, 3, 5, 7, 11, ...
            boolean ehPrimo;
            do
            {
                primo++;
                ehPrimo = true;

                for (long d = 2; d * d <= primo; d++)
                {
                    if (primo % d == 0)
                    {
                        ehPrimo = false;
                    }
                }
            } while (!ehPrimo);

            // Avanca o Fibonacci
            long proximoFib = fibAtual + fibAnterior;
            fibAnterior     = fibAtual;
            fibAtual        = proximoFib;

            // Termo = (par / fib) / (primo / impar)
            double termo = (double) (par * impar) / (double) (fib * primo);

            // Sinais alternados: +, -, +, -, ...
            if (i % 2 == 1)
            {
                resultado += termo;

                if (i > 1)
                {
                    sequencia += " + ";
                }
            }
            else
            {
                resultado -= termo;
                sequencia += " - ";
            }

            sequencia += "(" + par + "/" + fib + ")/(" + primo + "/" + impar + ")";
        }

        System.out.println("\n" + sequencia + " ...");
        System.out.printf("%nResultado: K = %.6f%n", resultado);

        scan.close();
    }
}
