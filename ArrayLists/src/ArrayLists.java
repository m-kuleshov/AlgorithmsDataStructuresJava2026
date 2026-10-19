import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/**
 * Лабораторна робота №2 - Java ArrayList.
 */
public class ArrayLists {

  /**
   * Метод main - початок програми.
   *
   * @param args - аргументи командного рядка
   */
  public static void main(String[] args) {
    // Перше завдання
    ArrayList<String> colors = new ArrayList<String>();
    colors.add("Green");
    colors.add("Red");
    colors.add("Blue");
    colors.add("White");
    colors.add("Black");
    System.out.println("Кольори: " + colors);

    // Друге завдання
    System.out.println("\nКольори (стовпчиком):");
    for (int i = 0; i < colors.size(); i++) {
      System.out.println(colors.get(i));
    }

    // Третє завдання
    colors.add(1, "Yellow");
    System.out.println("\nДодано жовтий колір на 1 індекс: " + colors);

    // Четверте завдання
    Scanner scanner = new Scanner(System.in);
    System.out.print("\nВведіть індекс:");
    Integer colorIndex = scanner.nextInt();
    if (colorIndex < colors.size()) {
      System.out.println("Колір за введеним індексом: " + colors.get(colorIndex));
    }

    // Пʼяте завдання
    colors.set(colorIndex, "Pink");
    System.out.println("\nЗамінено колір за введеним індексом: " + colors);

    // Шосте завдання
    colors.remove(3);
    System.out.println("\nВидалено колір за 3 індексом: " + colors);

    // Сьоме завдання
    System.out.println("\nЧи є колір Blue? " + colors.contains("Blue"));
    System.out.print("Введіть колір для пошуку:");
    String colorToFind = scanner.next();
    System.out.println("Чи є колір " + colorToFind + "? " + colors.contains(colorToFind));

    // Восьме завдання
    Collections.sort(colors);
    System.out.println("\nВідсортовані кольори: " + colors);

    // Девʼяте завдання
    ArrayList colorsNew = (ArrayList) colors.clone();
    colorsNew.add("Orange");
    System.out.println("\nПочатковий список кольорів: " + colors);
    System.out.println("Клонований список кольорів: " + colorsNew);

    // Десяте завдання
    Collections.reverse(colorsNew);
    System.out.println("\nРеверс клонованого списку кольорів: " + colorsNew);

    // Одинадцяте завдання
    System.out.println("\nЧи рівні списки кольорів? " + colors.equals(colorsNew));

    // Дванадцяте та Тринадцяте завдання
    System.out.println("\nЧи порожній список кольорів? " + colors.isEmpty());
    colors.clear();
    System.out.println("Чи порожній список кольорів після очищення? " + colors.isEmpty());

    // Чотирнадцяте завдання
    colors.add("Green");
    colors.add("Yellow");
    colors.add("Blue");
    colors.add("Orange");
    colors.ensureCapacity(20);

    // Пʼятнадцяте завдання
    colors.trimToSize();

  }

}
