import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
  public static void main(String[] args) {
    var scanner = new Scanner(System.in);
    try {
      System.out.print("Digite um número.\n> ");
      int n = scanner.nextInt();
      if (n % 2 == 0) {
        System.out.println("É par!");
      } else {
        System.out.println("É ímpar!");
      }
    } catch (InputMismatchException e) {
      System.out.print("Você não digitou um número. Por favor digite um número.");
    }
  }
}
