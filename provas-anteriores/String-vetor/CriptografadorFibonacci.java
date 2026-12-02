import java.util.Random;
import java.util.Scanner;

public class CriptografadorFibonacci 
{

    public static void main(String[] args) 
    {
        Scanner scan = new Scanner(System.in);
        Scanner scanStr = new Scanner(System.in);
        Random random = new Random();

        String alfabeto = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789 ";
        String ultimaMensagemCriptografada = null;
        int opcao = 0;

        do 
        {
            System.out.println("<<< Criptografador >>>");
            System.out.println("(1) criptografar mensagem");
            System.out.println("(2) exibir ultima mensagem criptografada");
            System.out.println("(3) sair");
            
            System.out.print("Opcao: ");
            opcao = scan.nextInt();

            switch (opcao) 
            {
                case 1: 
                {
                    System.out.print("Entre com uma frase: ");
                    String frase = scanStr.nextLine();

                    if (frase.isEmpty()) 
                    {
                        System.out.println("Erro: a frase nao pode estar vazia!\n");
                        break;
                    }

                    int qtdCaracteres = frase.length();
                    
                    long[] fib = new long[qtdCaracteres];
                    long ultimoFib = 0;

                    for (int i = 0; i < qtdCaracteres; i++) 
                    {
                        if (i == 0) 
                        {
                            fib[i] = 1;
                        } 
                        else if (i == 1) 
                        {
                            fib[i] = 2;
                        } 
                        else 
                        {
                            fib[i] = fib[i - 1] + fib[i - 2];
                        }
                        ultimoFib = fib[i];
                    }

                    long tamanhoCifradaLong = ultimoFib + 10;
                    
                    if (tamanhoCifradaLong > Integer.MAX_VALUE - 5) 
                    {
                        System.out.println("Erro: frase muito longa para gerar a mensagem criptografada!\n");
                        break;
                    }

                    int tamanhoCifrada = (int) tamanhoCifradaLong;
                    char[] cifrada = new char[tamanhoCifrada];

                    // Preenche tudo com caracteres aleatorios permitidos
                    for (int i = 0; i < tamanhoCifrada; i++) 
                    {
                        int idxAleatorio = random.nextInt(alfabeto.length());
                        cifrada[i] = alfabeto.charAt(idxAleatorio);
                    }

                    // Insere os caracteres da frase nas posicoes da sequencia de Fibonacci
                    for (int i = 0; i < qtdCaracteres; i++) 
                    {
                        int pos = (int) fib[i];
                        if (pos >= 0 && pos < tamanhoCifrada) 
                        {
                            cifrada[pos] = frase.charAt(i);
                        }
                    }

                    ultimaMensagemCriptografada = new String(cifrada);

                    System.out.println("\n# tamanho da frase: " + qtdCaracteres + " caracteres");

                    System.out.print("# sequencia de Fibonacci:");
                    for (int i = 0; i < qtdCaracteres; i++) 
                    {
                        System.out.print(" " + fib[i]);
                    }
                    System.out.println();

                    System.out.println("# mensagem criptografada:");
                    System.out.println(ultimaMensagemCriptografada + "\n");
                    break;
                }

                case 2: 
                {
                    if (ultimaMensagemCriptografada == null) 
                    {
                        System.out.println("Nenhuma mensagem foi criptografada ainda!\n");
                    } 
                    else 
                    {
                        System.out.println("\n# ultima mensagem criptografada:");
                        System.out.println(ultimaMensagemCriptografada + "\n");
                    }
                    break;
                }

                case 3:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Erro: opcao invalida! Escolha 1, 2 ou 3.\n");
            }
        } while (opcao != 3);

        scan.close();
        scanStr.close();
    }
}
