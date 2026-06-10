package vetores;

import java.util.Scanner;

public class exercicio03 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		int a[] = new int[5];
		int b[] = new int[5];
		int c[] = new int[5];
		for (int i = 0; i < 5; i++) {
			System.out.println("Informe um valor para o vetor a: " + (i));
			a[i] = ler.nextInt();

		}
		for (int i = 0; i < 5; i++) {
			System.out.println("Informe um valor para o vetor b: " + (i));
			b[i] = ler.nextInt();

		}

		System.out.println("Resultado da soma (vetor c)");
		for (int i = 0; i < 5; i++) {
			c[i] = a[i] + b[i];
			System.out.println("a[" + i + "] + b[" + i + "] = " + c[i]);
		}

		ler.close();

	}

}