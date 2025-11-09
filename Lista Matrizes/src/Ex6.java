import java.util.Scanner;
public class Ex6 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[][] matriz = new int[3][3];
        int contadorZeros = 0;

        System.out.println("---Preenchendo a matriz 3x3---");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Informe o valor para posição [" + i + "][" + j + "]: ");
                matriz[i][j] = entrada.nextInt();

                if (matriz[i][j] == 0) {
                    contadorZeros++;
                }
            }
        }

        System.out.println("\n---Matriz digitada---");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] + "\t");

            }
            System.out.println();
        }

        System.out.println("\nQuantidade de elementos iguais a zero: " + contadorZeros);

        entrada.close();
    }
}

