import java.util.Scanner;

public class matriz {
	public static void main(String[] args) {
		int[][] m = new int[3][3];
		int somaDiagonal = 0;
		Scanner sc = new Scanner(System.in);

		// Leitura dos valores
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print("Digite o valor para m[" + i + "][" + j + "]: ");
				m[i][j] = sc.nextInt();
			}
		}

		// Exibição da matriz
		System.out.println("\nMatriz 3x3:");
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(m[i][j] + " ");
			}
			System.out.println();
		}

		// Soma da diagonal principal
		for (int i = 0; i < 3; i++) {
			somaDiagonal += m[i][i];
		}
		System.out.println("\nSoma dos elementos da diagonal principal: " + somaDiagonal);
		sc.close();
	}
}
