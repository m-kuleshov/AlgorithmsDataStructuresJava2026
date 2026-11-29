import java.util.Scanner;

public class SecondTask {

  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);

    while (in.hasNextInt()) {
      int n = in.nextInt();
      int m = in.nextInt();

      int perimeter = 2 * (n + m);
      int area = n * m;

      System.out.printf("%d %d\n", perimeter, area);
    }
  }
}
