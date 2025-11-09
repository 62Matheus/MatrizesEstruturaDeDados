import java.util.Scanner;
public class Ex10 {
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);

        int[][] A = new int[3][3];
        boolean eNula = true;

        System.out.println("---Preenchendo a matriz A (3x3)---");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Informe o valor para posição [" + i + "][" + j + "]: ");
                A[i][j] = entrada.nextInt();

                if (A[i][j] != 0) {
                    eNula = false;
                }
            }
        }

        System.out.println("\n=== Matriz A ===");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(A[i][j] + "\t");

            }
            System.out.println();
        }

        if (eNula) {
            System.out.println("\nA matriz informada é NULA (todos os elementos são zero).");

        } else {
            System.out.println("\nA matriz informada NÃO é nula (existe pelo menos um valor diferente de zero).");
        }

        entrada.close();
    }
}

