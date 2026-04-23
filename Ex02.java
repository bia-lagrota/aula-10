package pctEx02;

import java.util.Scanner;

public class Ex02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite uma string: ");
		String texto = scanner.nextLine();
		
		int numCaracteres = texto.length();
		System.out.println("Número de caracteres: " + numCaracteres);
		
		String maiusculo = texto.toUpperCase();
		System.out.println("Em maiúsculo: " + maiusculo);
		
		int contadorVogais  = 0;
		String vogais = "aeiouAEIOU";
		
		for (int i = 0; i < texto.lenght(); i++) {
			char letra = texto.charAt(i);
			
			if (vogais.indexOf(letra) != - 1) {
				contadorVogais++;
				
			}
		}
		
	System.out.println("Número de vogais: " + contadorVogais);
	
	scanner.close();
 
	}

}
