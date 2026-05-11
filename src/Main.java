import java.util.*;
public class Main {
    public static void main(String[] args) {
        ProductManagement pm = new ProductManagement();

        List<Product> products = new ArrayList<>();
        products.add(new Product(3, "Laptop", 1200.0));
        products.add(new Product(1, "Mouse", 25.0));
        products.add(new Product(2, "Keyboard", 75.0));

        System.out.println(" All Products ");
        pm.displayProducts(products, p -> System.out.println(p));

        System.out.println("\n Products with prix > 50 ");
        pm.displayProductsByFilter(products, p -> p.getPrix() > 50, p -> System.out.println(p));

        System.out.println("\n Product Names ");
        System.out.println(pm.returnProductsNames(products, p -> p.getNom()));

        System.out.println("\n Created Product ");
        Product newProduct = pm.createProduct(() -> new Product(4, "Monitor", 300.0));
        System.out.println(newProduct);

        System.out.println("\n Sorted by ID ");
        List<Product> sorted = pm.sortProductsById(products, Comparator.comparingInt(Product::getId));
        sorted.forEach(System.out::println);

        System.out.println("\n Stream count ");
        System.out.println("Stream size: " + pm.convertToStream(products).count());
    }
}