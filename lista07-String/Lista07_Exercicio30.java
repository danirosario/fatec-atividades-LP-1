// daniela de toledo rosario

import java.util.Scanner;

public class Lista07_Exercicio30 
{
    public static void main(String[] args) 
    {
        Scanner scan = new Scanner(System.in);
        Scanner scanStr = new Scanner(System.in);

        String frase = "";
        String fraseEncriptografada = "";
        int opcao = 0;

        do 
        {
            System.out.println("\n---- menu ----");
            System.out.println(" 1 - Encriptografar");
            System.out.println(" 2 - Desincriptografar");
            System.out.println(" 3 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = scan.nextInt();
            scan.nextLine();

            switch (opcao) 
            {
                case 1:
                case 2:
                    fraseEncriptografada = "";
                    System.out.print("Insira uma frase para ser encriptografada ou desincriptografada: ");
                    frase = scan.nextLine();

                    for (int i = 0; i < frase.length(); i++) 
                    {
                        char c = frase.charAt(i);

                        if (c >= 'a' && c <= 'z') 
                        {
                            char criptografia = (char) ('a' + (c - 'a' + 13) % 26);
                            fraseEncriptografada += criptografia;
                        } 
                        else if (c >= 'A' && c <= 'Z') 
                        {
                            char criptografia = (char) ('A' + (c - 'A' + 13) % 26);
                            fraseEncriptografada += criptografia;
                        } 
                        else 
                        {
                            fraseEncriptografada += c;
                        }
                    }

                    System.out.println("Resultado: " + fraseEncriptografada);
                    break;

                case 3:
                    System.out.println("Fim do programa!");
                    break;

                default:
                    System.out.println("Opcao Invalida! Escolha uma das opcoes abaixo.");
                    break;
            }
        } 
        while (opcao != 3);
    }
}
