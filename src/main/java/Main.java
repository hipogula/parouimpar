import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
  public static void main(String[] args) {
    var scanner = new Scanner(System.in);
    try {
      System.out.print("Digite um ou mais números separado por espaços.\n> ");
      var numstr = scanner.nextLine();
      var numlist = numstr.split(" ");
      for (var num : numlist) {
        int n = Integer.parseInt(num);
        if (n % 2 == 0) {
          System.out.println(n + " é par!");
        } else {
          System.out.println(n + " é ímpar!");
        }
      }
    } catch (InputMismatchException e) {
      System.out.print("Você não digitou um número. Por favor digite um número.");
    }
  }
}
