import java.util.Scanner;

public class ROT_13 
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
                        
                        if (c >= 'a' && c <= 'z')
                        {
							char criptografia = (char)('a' + (c - 'a' + 13) % 26)
							resultado += criptografia;
						}
						else if (c >= 'A' && c <= 'Z')
						{
							char criptografia = (char)('A' + (c - 'A' + 13) % 26)
							resultado += criptografia;
						}
						else
						{
							resultado += c;
						}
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
