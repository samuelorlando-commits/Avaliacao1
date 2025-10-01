package AvaliaçãoMentoriaTech;

import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];
        double mediaFinal;

        //Entrada das notas
        System.out.println("Digite as 8 notas anuais: ");
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ":");
            notas[i] = scanner.nextDouble();

        }
        mediaFinal = (notas[0] + notas[1] + notas[2] + notas[3] + notas[4] + notas[5] + notas[6] + notas[7]) / 8;
        System.out.print("\n Media final : " + mediaFinal);

    }
}