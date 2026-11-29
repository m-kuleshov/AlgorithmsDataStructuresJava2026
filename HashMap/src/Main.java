public class Main {

  public static void main(String[] args) {
    Inventory inventory = new Inventory();

    // додавання товарів
    System.out.println("1) Додавання товарів");
    inventory.addProduct(new Product("P001", "Яблуко", 10));
    inventory.addProduct(new Product("P002", "Банан", 20));
    inventory.addProduct(new Product("P003", "Апельсин", 15));
    inventory.displayInventory();

    // додавання вже існуючого товару
    System.out.println("2) Додавання вже існуючого товару");
    inventory.addProduct(new Product("P001", "Яблуко", 2));
    inventory.displayInventory();

    // пошук товару за кодом
    System.out.println("3) Пошук товару за кодом");
    Product product = inventory.findProduct("P004");
    if (product != null) {
      System.out.println(product);
    }
    System.out.println();

    // видалення товару за кодом
    System.out.println("4) Видалення товару за кодом");
    inventory.removeProduct("P003");
    inventory.displayInventory();
  }
}
