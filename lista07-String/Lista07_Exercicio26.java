//daniela de toledo rosario

import java.util.Random;

public class Lista07_Exercicio26 
{
    private static final String VOGAIS = "aeiou";

    public static void main(String[] args) 
    {
        Random random = new Random();
        
        String sequenciaStr = "";
        int numeroAleatorio;
        char letraAleatoria;
        
        String letrasQueNaoConstam   = "";
        int maiorSequenciaRepetidos  = 0;
        int maiorSequenciaVogais     = 0;
        int maiorSequenciaAlfabetica = 0;

        for (int i = 0; i < 100; i++) 
        {
            numeroAleatorio = random.nextInt(26);
            letraAleatoria  = (char) (numeroAleatorio + 'a');
            
            sequenciaStr += letraAleatoria;
        }

        for (char c = 'a'; c <= 'z'; c++) 
        {
            boolean encontrada = false;
            
            for (int j = 0; j < sequenciaStr.length(); j++) 
            {
                if (sequenciaStr.charAt(j) == c) 
                {
                    encontrada = true;
                    break;
                }
            }
            if (!encontrada) 
            {
                letrasQueNaoConstam += c + " ";
            }
        }

        for (char c = 'a'; c <= 'z'; c++)
        {
            int contadorLetrasRepetidas = 0;

            for (int i = 0; i < sequenciaStr.length(); i++) 
            {
                char letra = sequenciaStr.charAt(i);
                if (letra == c) 
                {
                    contadorLetrasRepetidas++;
                    if (contadorLetrasRepetidas > maiorSequenciaRepetidos) 
                    {
                        maiorSequenciaRepetidos = contadorLetrasRepetidas;
                    }
                } 
                else 
                {
                    contadorLetrasRepetidas = 0;
                }
            }
        }

        int contadorVogais = 0;
        for (int i = 0; i < sequenciaStr.length(); i++)
        {
            char letra = sequenciaStr.charAt(i);
            if (VOGAIS.indexOf(letra) != -1)
            {
                contadorVogais++;
                if (contadorVogais > maiorSequenciaVogais)
                {
                    maiorSequenciaVogais = contadorVogais;
                }
            }
            else
            {
                contadorVogais = 0;
            }
        }

        int contadorSequenciaAlfabetica = 1;
        for (int i = 1; i < sequenciaStr.length(); i++)
        {
            char letraAnterior = sequenciaStr.charAt(i - 1);
            char letraAtual    = sequenciaStr.charAt(i);

            if (letraAtual == letraAnterior + 1)
            {
                contadorSequenciaAlfabetica++;
                if (contadorSequenciaAlfabetica > maiorSequenciaAlfabetica)
                {
                    maiorSequenciaAlfabetica = contadorSequenciaAlfabetica;
                }
            }
            else
            {
                contadorSequenciaAlfabetica = 1;
            }
        }

        System.out.println(sequenciaStr);
        System.out.println("\nLetras do alfabeto que nao constam: " + letrasQueNaoConstam);
        System.out.println("Maior sequencia de letras repetidas:  " + maiorSequenciaRepetidos);
        System.out.println("Maior sequencia de vogais:            " + maiorSequenciaVogais);
        System.out.println("Maior sequencia em ordem alfabetica:  " + maiorSequenciaAlfabetica);
    }
}
