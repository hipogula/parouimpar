import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (var scanner = new Scanner(System.in)) {
            System.out.println("Par ou Ímpar?");
            System.out.println("Digite números separados por espaços, vírgulas ou ponto e vírgula.");
            System.out.println("Digite 'sair' para encerrar.");
            while (true) {
                System.out.print("\n> ");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String input = scanner.nextLine().trim();
                if (input.equalsIgnoreCase("sair")) {
                    System.out.println("Programa encerrado.");
                    break;
                }
                if (input.isEmpty()) {
                    System.out.println("Nenhum número foi informado.");
                    continue;
                }
                String[] numbers = input.split("[\\s,;]+");
                int validNumbers = 0;
                int invalidNumbers = 0;
                int min = Integer.MAX_VALUE;
                int max = Integer.MIN_VALUE;
                for (String number : numbers) {
                    try {
                        int n = Integer.parseInt(number);
                        if (n % 2 == 0) {
                            System.out.println(n + " é par!");
                        } else {
                            System.out.println(n + " é ímpar!");
                        }
                        if (n < min) {
                            min = n;
                        }
                        if (n > max) {
                            max = n;
                        }
                        validNumbers++;
                    } catch (NumberFormatException e) {
                        System.out.println("'" + number + "' não é um número válido.");
                        invalidNumbers++;
                    }
                }
                System.out.println("\nResultado da sequência:");
                System.out.println("Números válidos: " + validNumbers);
                System.out.println("Números inválidos: " + invalidNumbers);

                if (validNumbers > 0) {
                    System.out.println("Menor número: " + min);
                    System.out.println("Maior número: " + max);
                }
            }
        }
    }
}
