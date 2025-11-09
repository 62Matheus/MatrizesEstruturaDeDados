import java.util.Scanner;
public class Ex15 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[][] A = new int[4][4];
        boolean triangularSuperior = true;

        System.out.println("Informe os elementos da matriz 4x4:");

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("A[" + i + "][" + j + "] = ");
                A[i][j] = entrada.nextInt();
            }
        }

        for (int i = 1; i < 4; i++) {
            for (int j = 0; j < i; j++) {
                if (A[i][j] != 0) {
                    triangularSuperior = false;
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

        if (triangularSuperior) {
            System.out.println("\nA matriz informada É uma matriz triangular superior!");

        } else {
            System.out.println("\nA matriz informada NÃO é uma matriz triangular superior.");
        }

        entrada.close();
    }
}