import java.util.Random;

public class OrdenarParesVetor 
{
    public static void main(String[] args) 
    {
        Random random = new Random();

        // 1. Tamanho aleatorio entre 5 e 20 (inclusive)
        int tamanho = random.nextInt(20 - 5 + 1) + 5;
        int[] v = new int[tamanho];

        // 2. Preencher com valores unicos entre 42 e 73 (inclusive)
        int preenchidos = 0;
        while (preenchidos < tamanho) 
        {
            int numero = random.nextInt(73 - 42 + 1) + 42;
            boolean repetido = false;

            for (int i = 0; i < preenchidos; i++) 
            {
                if (v[i] == numero) 
                {
                    repetido = true;
                    break;
                }
            }

            if (!repetido) 
            {
                v[preenchidos] = numero;
                preenchidos++;
            }
        }

        // 3. Imprimir vetor gerado
        System.out.println("Vetor V de tamanho: " + tamanho);
        System.out.print("Elementos do Vetor V: ");
        for (int i = 0; i < tamanho; i++) 
        {
            System.out.print(v[i]);
            if (i < tamanho - 1) 
            {
                System.out.print(", ");
            } 
            else 
            {
                System.out.println(".");
            }
        }

        // 4. Ordenar apenas os elementos PARES em ordem crescente
        for (int i = 0; i < tamanho - 1; i++) 
        {
            if (v[i] % 2 == 0) 
            {
                for (int j = i + 1; j < tamanho; j++) 
                {
                    if (v[j] % 2 == 0 && v[i] > v[j]) 
                    {
                        int temp = v[i];
                        v[i] = v[j];
                        v[j] = temp;
                    }
                }
            }
        }

        // 5. Imprimir vetor ordenado
        System.out.print("Vetor V ordenado:     ");
        for (int i = 0; i < tamanho; i++) 
        {
            System.out.print(v[i]);
            if (i < tamanho - 1) 
            {
                System.out.print(", ");
            } 
            else 
            {
                System.out.println(".");
            }
        }
    }
}
