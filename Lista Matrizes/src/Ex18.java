import java.util.Scanner;
public class Ex18 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[][] A = new int[3][3];
        int[][] At = new int[3][3];

        System.out.println("Informe os elementos da matriz A (3x3):");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("A[" + i + "][" + j + "] = ");
                A[i][j] = entrada.nextInt();
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                At[j][i] = A[i][j];
            }
        }

        System.out.println("\n---Matriz Original---");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(A[i][j] + "\t");

            }
            System.out.println();
        }

        System.out.println("\n---Matriz Transposta---");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(At[i][j] + "\t");

            }
            System.out.println();
        }

        entrada.close();
    }
}