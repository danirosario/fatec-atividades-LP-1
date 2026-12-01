import java.util.Scanner;

public class Lista07_Exercicio25 
{
    private static final String SIMBOLOS_PERMITIDOS = "!@#$%&*()+";

    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        
        boolean senhaValida = false;
        String senha        = "";

        while (!senhaValida) 
        {
            System.out.print("Senha: ");
            senha = scanner.nextLine();

            int tamanho    = senha.length();
            int letras     = 0;
            int maiusculas = 0;
            int minusculas = 0;
            int numeros    = 0;
            int simbolos   = 0;

            for (int i = 0; i < senha.length(); i++) 
            {
                char c = senha.charAt(i);

                if (Character.isUpperCase(c)) 
                {
                    maiusculas++;
                    letras++;
                } 
                else if (Character.isLowerCase(c)) 
                {
                    minusculas++;
                    letras++;
                } 
                else if (Character.isDigit(c)) 
                {
                    numeros++;
                } 
                else if (SIMBOLOS_PERMITIDOS.indexOf(c) != -1) 
                {
                    simbolos++;
                }
            }

            boolean okTamanho  = (tamanho  >= 10);
            boolean okLetras   = (letras   >= 3 && maiusculas >= 1 && minusculas >= 1);
            boolean okNumeros  = (numeros  >= 3);
            boolean okSimbolos = (simbolos >= 2);

            System.out.println("Regras");
            System.out.println("Tamanho 10: "                              + tamanho  + " " + (okTamanho ? "(ok)" : "(x)"));
            System.out.println("Letras 3 (inclui maiuscula e minuscula): " + letras   + " " + (okLetras ? "(ok)" : "(x)"));
            System.out.println("Numeros 3: "                               + numeros  + " " + (okNumeros ? "(ok)" : "(x)"));
            System.out.println("Simbolos 2: "                              + simbolos + " " + (okSimbolos ? "(ok)" : "(x)"));

            if (okTamanho && okLetras && okNumeros && okSimbolos) 
            {
                System.out.println("Senha aprovada! Parabens!");
                senhaValida = true;
            } 
            else 
            {
                System.out.println("Senha reprovada! Tente novamente.");
            }
        }
    }
}
