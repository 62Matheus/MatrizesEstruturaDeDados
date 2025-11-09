import java.util.Scanner;
public class Ex8 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[][] matriz = new int[3][3];
        int somaPrincipal = 0;
        int somaSecundaria = 0;

        System.out.println("---Preenchendo a matriz 3x3---");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Informe o valor para posição [" + i + "][" + j + "]: ");
                matriz[i][j] = entrada.nextInt();

            }
        }

            System.out.println("\n---Matriz digitada---");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(matriz[i][j] + "\t");
                }
                System.out.println();
            }

            for (int i = 0; i < 3; i++) {
                somaPrincipal += matriz[i][i];
                somaSecundaria += matriz[i][2 - i];
            }

            System.out.println("\nSoma da diagonal principal: " + somaPrincipal);
            System.out.println("Soma da diagonal secundária: " + somaSecundaria);

            entrada.close();
        }
    }