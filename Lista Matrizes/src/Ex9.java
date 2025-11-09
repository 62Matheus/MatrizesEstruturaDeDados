import java.util.Scanner;
public class Ex9 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[][] A = new int[3][3];
        int[][] oposta = new int[3][3];

        System.out.println("---Preenchendo a matriz A (3x3)---");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Informe o valor para posição [" + i + "][" + j + "]: ");
                A[i][j] = entrada.nextInt();
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                oposta[i][j] = -A[i][j];
            }
        }

        System.out.println("\n---Matriz A---");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(A[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\n---Matriz Oposta de A--");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(oposta[i][j] + "\t");
            }
            System.out.println();
        }

        entrada.close();
    }
}

