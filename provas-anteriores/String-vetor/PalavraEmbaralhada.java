import java.util.Scanner;

public class PalavraEmbaralhada {

    public static void main(String[] args) {
		System.out.println(Embaralhar("Dona Benta e vovo"));
		System.out.println(Embaralhar("O macaco Caco e marrom"));
	}
	
	static String Embaralhar(String frase) {
	    int meio = frase.length() / 2;
	    String primeiraMetade = frase.substring(0, meio);
	    String segundaMetade  = new StringBuilder(frase.substring(meio)).reverse().toString();
	    
	  //System.out.println("Primeira metade :" + primeiraMetade);
	  //System.out.println("Segunda metade :" + segundaMetade );	
	    
	  //System.out.println("Primeira metade tamanho:" + primeiraMetade.length());
	  //System.out.println("Segunda metade tamanho:" + segundaMetade.length());	
	    
	    String resultado = "";
	    for (int i = 0; i < primeiraMetade.length(); i++) {
	        resultado += primeiraMetade.charAt(i) + "" + segundaMetade.charAt(i);
	    }
	    if (segundaMetade.length() > primeiraMetade.length()) {
	        resultado += segundaMetade.charAt(segundaMetade.length()-1);
	    }
	    return resultado;
	}
}
