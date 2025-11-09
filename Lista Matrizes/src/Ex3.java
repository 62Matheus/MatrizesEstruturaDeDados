import java.util.Scanner;
public class Ex3 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[][] matriz = new int[3][3];
        int maior = Integer.MIN_VALUE;
        int linhaMaior = 0;
        int colunaMaior = 0;

        System.out.println("---Maior valor da matriz 3x3--");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Informe o valor para posição [" + i + "][" + j + "]: ");
                matriz[i][j] = entrada.nextInt();


                if (matriz[i][j] > maior) {
                    maior = matriz[i][j];
                    linhaMaior = i;
                    colunaMaior = j;
                }
            }
        }

        System.out.println("\n---Exibindo a matriz---");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] + "\t");

            }
            System.out.println();

        }
        System.out.println("\nMaior valor: " + maior);
        System.out.println("Localização → Linha: " + linhaMaior + " | Coluna: " + colunaMaior);

        entrada.close();
    }
}

