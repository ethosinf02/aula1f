package IF;

import java.util.Scanner;

public class Desafio01 {

	public static void main(String[] args) {
		// ENTRADA
		double n1, n2, n3, n4;

		Scanner senai = new Scanner(System.in);

		System.out.println("Informe a primeira Nota");
		n1 = senai.nextDouble();

		System.out.println("Informe a segunda Nota");
		n2 = senai.nextDouble();

		System.out.println("Informe a terceira Nota");
		n3 = senai.nextDouble();

		System.out.println("Informe a quarta Nota");
		n4 = senai.nextDouble();
		senai.close();
		// Terminou a entrada

		// processamenento
		double media = (n1 + n2 + n3 + n4) / 4;

		// Saida
		if (media >= 6) {
			System.out.println("A média é: " + media + " Aprovado");
		} else {
			System.out.println("A média é: " + media + " Reprovado");
		}

	}

}
