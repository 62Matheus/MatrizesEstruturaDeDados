import java.util.Scanner;
public class Ex1 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[][] matriz = new int[2][4];

        System.out.println("---Matriz 2x4---");

        for (int i = 0; i < 2; i++) {

            for (int j = 0; j < 4; j++) {
                System.out.print("Informe o valor para posição [" + i + "][" + j + "]: ");
                matriz[i][j] = entrada.nextInt();
            }
        }

        System.out.println("\n---Exibindo a matriz 2x4---");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(matriz[i][j] + "\t");
            }

            System.out.println();
        }

        entrada.close();
    }
}

