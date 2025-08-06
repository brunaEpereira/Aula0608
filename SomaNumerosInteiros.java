package desafios;

import java.util.ArrayList;
import java.util.Scanner;

public class SomaNumerosInteiros {
	public static void main(String[] args) {
		
		ArrayList<Integer> numeros = new ArrayList<>();
		Scanner ler = new Scanner(System.in);
		
		int soma = 0;
		
		System.out.print("Digitre 5 números: ");
		
		for (int i = 0; i < 4; i++) {
			System.out.println("Números " + (i + 1) + ": ");
			
			int numero = ler.nextInt();
			
			numeros.add(numero);
			soma += numero;
			
			System.out.println("A soma dos numeros digitados é: " + soma);
			
			ler.close();
			
		}
	}

}
