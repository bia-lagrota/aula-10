package pctEx05;

import java.util.Scanner;

public class Ex05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
       Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite uma palavra: ");
        String texto = sc.nextLine();
        
        String invertida = "";
        
        for (int i = texto.length() - 1; i >= 0; i--) {
            invertida += texto.charAt(i);
        }
        
        System.out.println("Invertida: " + invertida);
        

	}

}
