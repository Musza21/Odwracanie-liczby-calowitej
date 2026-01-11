import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Podaj liczbe całkowitą:");
    String liczba = scanner.nextLine();
    for (int i = liczba.length() - 1; i >= 0; i--) {
      System.out.print(liczba.charAt(i));
    }

    scanner.close();
  }
}