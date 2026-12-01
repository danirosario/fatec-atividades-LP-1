// daniela de toledo rosario

import java.util.Scanner;

public class ZenitPolar 
{
    public static void main(String[] args) 
    {
        Scanner scan = new Scanner(System.in);

        int opcao = 0;

        do 
        {
            System.out.println("\n---- menu ----");
            System.out.println(" 1 - Encriptografar");
            System.out.println(" 2 - Desincriptografar");
            System.out.println(" 3 - Sair");
            System.out.print("\nEscolha uma opcao: ");
            opcao = scan.nextInt();
            scan.nextLine();

            switch (opcao) 
            {
                case 1:
                case 2:
                    System.out.print("\nInsira uma frase para ser encriptografada ou desincriptografada: ");
                    String texto = scan.nextLine();
                    String resultado = "";

                    for (int i = 0; i < texto.length(); i++) 
                    {
                        char c = texto.charAt(i);
                        char substituido = c;

                        switch (c) 
                        {
                            case 'z': case 'Z': substituido = (c == 'z') ? 'p' : 'P'; break;
                            case 'p': case 'P': substituido = (c == 'p') ? 'z' : 'Z'; break;

                            case 'e': case 'E': substituido = (c == 'e') ? 'o' : 'O'; break;
                            case 'o': case 'O': substituido = (c == 'o') ? 'e' : 'E'; break;

                            case 'n': case 'N': substituido = (c == 'n') ? 'l' : 'L'; break;
                            case 'l': case 'L': substituido = (c == 'l') ? 'n' : 'N'; break;

                            case 'i': case 'I': substituido = (c == 'i') ? 'a' : 'A'; break;
                            case 'a': case 'A': substituido = (c == 'a') ? 'i' : 'I'; break;

                            case 't': case 'T': substituido = (c == 't') ? 'r' : 'R'; break;
                            case 'r': case 'R': substituido = (c == 'r') ? 't' : 'T'; break;
                        }

                        resultado += substituido;
                    }

                    if (opcao == 1) 
                    {
                        System.out.println("\n\tTexto encriptografado: " + resultado);
                    } 
                    else 
                    {
                        System.out.println("\n\tTexto desincriptografado: " + resultado);
                    }
                    break;

                case 3:
                    System.out.println("\n\n\tFim do programa!");
                    break;

                default:
                    System.out.println("\nOpcao Invalida! Escolha uma das opcoes abaixo.");
                    break;
            }
        } while (opcao != 3);

        scan.close();
    }
}
