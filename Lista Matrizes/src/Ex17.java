import java.util.Scanner;
public class Ex17 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int[][] A = new int[4][4];

        System.out.println("Informe os elementos da matriz 4x4:");

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("A[" + i + "][" + j + "] = ");
                A[i][j] = entrada.nextInt();
            }
        }

        for (int i = 1; i < 4; i++) {
            for (int j = 0; j < i; j++) {
                A[i][j] = 0;
            }
        }

        System.out.println("\n---Matriz Triangular Superior---");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(A[i][j] + "\t");
            }
            System.out.println();
        }

        entrada.close();
    }
}