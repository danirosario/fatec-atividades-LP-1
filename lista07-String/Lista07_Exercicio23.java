//daniela de toledo rosario

import java.util.Scanner;

public class Lista07_Exercicio23 
{
    public static void main(String[] args) 
    {
        Scanner scan = new Scanner(System.in);

        System.out.print("Insira seu nome completo: ");
        String nomeCompleto = scan.nextLine().trim();

        String[] partes = nomeCompleto.split("\\s+");
        String sobrenome = partes[partes.length - 1];

        System.out.println("Sobrenome: " + sobrenome);
    }
}

