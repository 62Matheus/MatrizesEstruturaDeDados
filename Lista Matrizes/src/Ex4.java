import java.util.Scanner;
public class Ex4 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[][] matriz = new int[3][3];
        boolean encontrado = false;
        int linhaEncontrada = -1;
        int colunaEncontrada = -1;

        System.out.println("---Preenchendo a matriz 3x3---");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Informe o valor para posição [" + i + "][" + j + "]: ");
                matriz[i][j] = entrada.nextInt();
            }
        }

        System.out.print("\nInforme o valor que deseja buscar: ");
        int x = entrada.nextInt();


        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (matriz[i][j] == x) {
                    encontrado = true;
                    linhaEncontrada = i;
                    colunaEncontrada = j;
                    break;
                }
            }

            if (encontrado) break;
        }


        if (encontrado) {
            System.out.println("\nElemento " + x + " encontrado!");
            System.out.println("Localização → Linha: " + linhaEncontrada + " | Coluna: " + colunaEncontrada);

        } else {
            System.out.println("\nElemento " + x + " não encontrado na matriz.");
        }

        entrada.close();
    }
}

