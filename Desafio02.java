package IF;

import java.util.Scanner;

public class Desafio02 {
	public static void main(String[] args) {
		int dia;

		Scanner ler = new Scanner(System.in);

		System.out.println("Informe o dia da semana");
		dia = ler.nextInt();
		ler.close();
		if (dia == 1) {
			System.out.println("Domingo");
		} else if (dia == 2) {
			System.out.println("Segunda");
		} else if (dia == 3) {
			System.out.println("Terça");
		} else if (dia == 4) {
			System.out.println("Quarta");
		} else if (dia == 5) {
			System.out.println("Quinta");
		} else if (dia == 6) {
			System.out.println("Sexta");
		} else if (dia == 7) {
			System.out.println("Sábado");
		} else {
			System.out.println("Dia Inválido!!!");
		}
	}

}
