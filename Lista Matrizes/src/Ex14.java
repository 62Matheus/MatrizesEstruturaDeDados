import java.util.Scanner;
public class Ex14 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[][] A = new int[4][4];
        boolean triangularInferior = true;

        System.out.println("Informe os elementos da matriz 4x4:");

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("A[" + i + "][" + j + "] = ");
                A[i][j] = entrada.nextInt();
            }
        }

        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < 4; j++) { // somente elementos acima da diagonal
                if (A[i][j] != 0) {
                    triangularInferior = false;
                    break;
                }
            }
        }

        System.out.println("\nMatriz informada:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(A[i][j] + " ");

            }
            System.out.println();
        }

        if (triangularInferior) {
            System.out.println("\nA matriz informada É uma matriz triangular inferior!");

        } else {
            System.out.println("\nA matriz informada NÃO é uma matriz triangular inferior.");
        }

        entrada.close();
    }
}