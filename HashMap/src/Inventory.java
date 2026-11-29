import java.util.HashMap;
import java.util.Map;

public class Inventory {

  private Map<String, Product> products;

  public Inventory() {
    this.products = new HashMap<>();
  }

  public void addProduct(Product product) {
    if (products.containsKey(product.getProductCode())) {
      Product existingProduct = products.get(product.getProductCode());
      existingProduct.setQuantity(existingProduct.getQuantity() + product.getQuantity());
      System.out.println("Товар оновлено: " + existingProduct);
    } else {
      products.put(product.getProductCode(), product);
      System.out.println("Товар додано: " + product);
    }
  }

  public void removeProduct(String productCode) {
    if (products.containsKey(productCode)) {
      Product removedProduct = products.remove(productCode);
      System.out.println("Товар видалено: " + removedProduct);
    } else {
      System.out.println("Товар не знайдено: " + productCode);
    }
  }

  public Product findProduct(String productCode) {
    if (products.containsKey(productCode)) {
      return products.get(productCode);
    } else {
      System.out.println("Товар не знайдено: " + productCode);
      return null;
    }
  }

  public void displayInventory() {
    if (products.isEmpty()) {
      System.out.println("Інвентар пустий.");
    } else {
      System.out.println("\n============ Інвентар ============");
      for (Product product : products.values()) {
        System.out.println(product);
      }
      System.out.println("==================================\n");
    }
  }
}
