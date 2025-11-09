import java.util.Scanner;
public class Ex20 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[][] A = new int[3][3];
        int[][] B = new int[3][3];
        int[][] C = new int[3][3];

        System.out.println("Informe os elementos da matriz A (3x3):");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("A[" + i + "][" + j + "] = ");
                A[i][j] = entrada.nextInt();
            }
        }

        System.out.println("\nInforme os elementos da matriz B (3x3):");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("B[" + i + "][" + j + "] = ");
                B[i][j] = entrada.nextInt();
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                C[i][j] = 0;
                for (int k = 0; k < 3; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        System.out.println("\n---Matriz A---");
        imprimirMatriz(A);

        System.out.println("\n---Matriz B---");
        imprimirMatriz(B);

        System.out.println("\n---Matriz C (A × B)---");
        imprimirMatriz(C);

        entrada.close();
    }

    public static void imprimirMatriz(int[][] M) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(M[i][j] + "\t");
            }
            System.out.println();
        }
    }
}