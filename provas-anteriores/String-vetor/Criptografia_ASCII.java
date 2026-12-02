import java.util.Scanner;

public class Criptografia_ASCII
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);

        int opcao = 0;

        do
        {
            System.out.println("\n---- menu ----");
            System.out.println(" 1 - Criptografar mensagem");
            System.out.println(" 2 - Descriptografar mensagem");
            System.out.println(" 3 - Sair");
            System.out.print("\nEscolha uma opcao: ");

            opcao = Integer.scan.nextInt();
            scan.nextLine();

            switch (opcao)
            {
                case 1:
                    System.out.print("\nMensagem: ");
                    String texto = scan.nextLine();
                    String criptografado = "";
                    boolean caractereValido = true;

                    // Cada caractere vira seu codigo ASCII com 3 digitos
                    for (int i = 0; i < texto.length(); i++)
                    {
                        int codigo = texto.charAt(i);

                        if (codigo > 999)
                        {
                            caractereValido = false;
                        }
                        else
                        {
                            if (codigo < 100)
                            {
                                criptografado += "0";
                            }
                            if (codigo < 10)
                            {
                                criptografado += "0";
                            }
                            criptografado += codigo;
                        }
                    }

                    if (caractereValido)
                    {
                        System.out.println("\n\tSaida: " + criptografado);
                    }
                    else
                    {
                        System.out.println("\n\tErro: a mensagem possui caractere que nao cabe em 3 digitos.");
                    }
                    break;

                case 2:
                    System.out.print("\nMensagem: ");
                    String numeros = scan.nextLine().trim();
                    String descriptografado = "";
                    boolean mensagemValida = true;

                    // Validacao: nao vazia e tamanho multiplo de 3
                    if (numeros.length() == 0 || numeros.length() % 3 != 0)
                    {
                        mensagemValida = false;
                    }

                    // Validacao: somente numeros de 0 a 9
                    for (int i = 0; i < numeros.length(); i++)
                    {
                        char c = numeros.charAt(i);

                        if (c < '0' || c > '9')
                        {
                            mensagemValida = false;
                        }
                    }

                    if (mensagemValida)
                    {
                        // Cada grupo de 3 digitos vira um caractere
                        for (int i = 0; i < numeros.length(); i += 3)
                        {
                            int codigo = (numeros.charAt(i) - '0') * 100
                                       + (numeros.charAt(i + 1) - '0') * 10
                                       + (numeros.charAt(i + 2) - '0');

                            descriptografado += (char) codigo;
                        }

                        System.out.println("\n\tSaida: " + descriptografado);
                    }
                    else
                    {
                        System.out.println("\n\tErro: mensagem invalida! Use somente numeros de 0 a 9 e uma quantidade de digitos multipla de 3.");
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
