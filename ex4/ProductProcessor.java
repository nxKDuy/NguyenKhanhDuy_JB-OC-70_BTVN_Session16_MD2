package ex4;

import java.util.List;

public interface ProductProcessor {
    // Phương thức abstract tính tổng giá trị
    double calculateTotalValue(List<Product> products);

    // Phương thức static in danh sách 
    static void printProductList(List<Product> products) {
        if (products == null || products.isEmpty()) {
            System.out.println("Danh sach trong.");
            return;
        }
        for (Product p : products) {
            System.out.println(p);
        }
    }

    // Phương thức default kiểm tra có sản phẩm trên 100 
    default boolean hasExpensiveProduct(List<Product> products) {
        if (products == null || products.isEmpty()) {
            return false;
        }
        return products.stream().anyMatch(p -> p.getPrice() > 100);
    }
}
