import java.util.Scanner;
public class Ex12 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int[][] A = new int[3][3];
        boolean identidade = true;

        System.out.println("Informe os elementos da matriz 3x3:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("A[" + i + "][" + j + "] = ");
                A[i][j] = entrada.nextInt();
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (i == j && A[i][j] != 1) {
                    identidade = false;

                } else if (i != j && A[i][j] != 0) {
                    identidade = false;
                }
            }
        }

        System.out.println("\nMatriz informada:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }

        if (identidade) {
            System.out.println("\nA matriz informada É uma matriz identidade!");

        } else {
            System.out.println("\nA matriz informada NÃO é uma matriz identidade.");
        }

        entrada.close();
    }
}