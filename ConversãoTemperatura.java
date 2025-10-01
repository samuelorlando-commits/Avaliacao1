package AvaliaçãoMentoriaTech;

import java.util.Scanner;

public class ConversãoTemperatura {
    public static void main(String[] args) {
        // Criar um objeto Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Solicitar que o usuário informe a temperatura em Celsius
        System.out.print("Digite a temperatura em Celsius: ");
        double celsius = scanner.nextDouble();

        // Converter a temperatura para Fahrenheit
        double fahrenheit = (celsius * 9 / 5) + 32;

        // Exibir o resultado
        System.out.println("A temperatura em Fahrenheit é: " + fahrenheit);

        // Fechar o scanner
        scanner.close();
    }
}

