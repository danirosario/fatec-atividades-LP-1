// daniela de toledo rosario

import java.util.Scanner;

public class Lista07_Exercicio24 
{
    public static void main(String[] args) 
    {
        Scanner scan = new Scanner(System.in);

        String sequencia = "";
        int maior = 0;
        int contador = 0;

        System.out.print("Digite a sequência de 0s e 1s: ");
        sequencia = scan.nextLine().trim();

        for (int i = 0; i < sequencia.length(); i++) 
        {
            char c = sequencia.charAt(i);
            if (c == '1') 
            {
                contador++;
                if (contador > maior) 
                {
                    maior = contador;
                }
            } 
            else 
            {
                contador = 0;
            }
        }

        System.out.println("Maior sequencia de 1: " + maior);
    }
}
