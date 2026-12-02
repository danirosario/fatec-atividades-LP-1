import java.util.Scanner;

public class ROT_13_ComChecksum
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

                    // Checksum da mensagem original
                    int somaTexto = 0;
                    String detalheTexto = "(";

                    for (int i = 0; i < texto.length(); i++)
                    {
                        char c = texto.charAt(i);

                        somaTexto += c;

                        if (i > 0)
                        {
                            detalheTexto += "+";
                        }
                        detalheTexto += (int) c;

                        // ROT-13
                        if (c >= 'a' && c <= 'z')
                        {
                            char criptografia = (char)('a' + (c - 'a' + 13) % 26);
                            resultado += criptografia;
                        }
                        else if (c >= 'A' && c <= 'Z')
                        {
                            char criptografia = (char)('A' + (c - 'A' + 13) % 26);
                            resultado += criptografia;
                        }
                        else
                        {
                            resultado += c;
                        }
                    }
                    detalheTexto += ")";

                    // Checksum da mensagem de saida
                    int somaResultado = 0;
                    String detalheResultado = "(";

                    for (int i = 0; i < resultado.length(); i++)
                    {
                        char c = resultado.charAt(i);

                        somaResultado += c;

                        if (i > 0)
                        {
                            detalheResultado += "+";
                        }
                        detalheResultado += (int) c;
                    }
                    detalheResultado += ")";

                    System.out.println("\n\tMensagem: " + texto);
                    System.out.println("\tChecksum: " + somaTexto + " " + detalheTexto);

                    if (opcao == 1)
                    {
                        System.out.println("\n\tTexto encriptografado: " + resultado);
                    }
                    else
                    {
                        System.out.println("\n\tTexto desincriptografado: " + resultado);
                    }

                    System.out.println("\tChecksum: " + somaResultado + " " + detalheResultado);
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
