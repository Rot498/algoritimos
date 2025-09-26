import java.util.Scanner;

public class vetores {
	public static void main(String[] args) {
		double[] notas = new double[10];
		Scanner sc = new Scanner(System.in);

		for (int i = 0; i < 10; i++) {
			System.out.print("Digite a nota do aluno " + (i + 1) + ": ");
			notas[i] = sc.nextDouble();
		}

		System.out.println("\nNota do índice 7: " + notas[7]);
		System.out.println("Nota do índice 9: " + notas[9]);
		sc.close();
	}
}
