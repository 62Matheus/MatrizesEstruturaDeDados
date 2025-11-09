import java.util.Scanner;
public class Ex11 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[][] A = new int[3][3];
        boolean eDiagonal = true;

        System.out.println("---Preenchendo a matriz A 3x3---");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Informe o valor para posição [" + i + "][" + j + "]: ");
                A[i][j] = entrada.nextInt();

                if (i != j && A[i][j] != 0) {
                    eDiagonal = false;
                }
            }
        }

        System.out.println("\n---Matriz A---");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(A[i][j] + "\t");
            }
            System.out.println();
        }

        if (eDiagonal) {
            System.out.println("\nA matriz informada É DIAGONAL (todos os elementos fora da diagonal principal são zero).");

        } else {
            System.out.println("\nA matriz informada NÃO é diagonal (há elementos fora da diagonal principal diferentes de zero).");
        }

        entrada.close();
    }
}