// daniela de toledo rosario

import java.util.Scanner;

public class Lista07_Exercicio29 
{
    public static void main(String[] args) 
    {
        Scanner scan = new Scanner(System.in);
        Scanner scanStr = new Scanner(System.in);

        String frase = "";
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
                    System.out.print("Insira uma frase para ser encriptografada ou desincriptografada: ");
                    frase = scan.nextLine();

                    String saida = "";
		
					char   letra = '.';
					
					String zenitPolar = "zenitpolarZENITPOLAR";
					String polarZenit = "polarzenitPOLARZENIT";
					
					for ( int j = 0 ; j < frase.length() ; j++ ) 
					{
						letra = frase.charAt(j);
						
						for ( int i = 0 ; i < zenitPolar.length() ; i++ ) 
						{
							if ( letra == zenitPolar.charAt(i) ) 
							{
								letra = polarZenit.charAt(i);
								break;
							}
						}
						
						saida += letra;
					}
					
					System.out.println(saida);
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
