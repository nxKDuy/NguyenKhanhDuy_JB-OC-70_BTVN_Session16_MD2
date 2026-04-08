package ex4;

import java.util.List;

public class ProductProcessorImpl implements ProductProcessor {

    @Override
    public double calculateTotalValue(List<Product> products) {
        if (products == null || products.isEmpty()) {
            return 0;
        }
        
        return products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }
}
