package ex4;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Ao thun", 50.0));
        products.add(new Product("Quan Jean", 120.0));
        products.add(new Product("Balo", 80.0));
        products.add(new Product("Giay the thao", 150.0));

        ProductProcessor processor = new ProductProcessorImpl();

        System.out.println("--- DANH SACH SAN PHAM ---");
        ProductProcessor.printProductList(products);

        System.out.println("\n--- KIEM TRA SAN PHAM DAT TIEN (> 100) ---");
        if (processor.hasExpensiveProduct(products)) {
            System.out.println("Co san pham nhieu tien (> 100):"); 
            products.stream()
                    .filter(p -> p.getPrice() > 100)
                    .forEach(System.out::println);
        } else {
            System.out.println("Khong co san pham dat tien");
        }

        System.out.println("\n--- TONG GIA TRI ---");
        double total = processor.calculateTotalValue(products);
        System.out.println("Tong gia tri cac san pham: " + total);
    }
}
