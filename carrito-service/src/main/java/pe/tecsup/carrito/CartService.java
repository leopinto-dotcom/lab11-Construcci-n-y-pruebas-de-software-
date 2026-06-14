package pe.tecsup.carrito;

import java.util.ArrayList;
import java.util.List;

public class CartService {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        if (product == null)
            throw new IllegalArgumentException("Product cannot be null");
        if (product.getPrice() < 0)
            throw new IllegalArgumentException("Price cannot be negative");
        products.add(product);
    }

    public double getTotal() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }

    public double getTotalWithDiscount() {
        double total = getTotal();
        return total > 100 ? total * 0.9 : total;
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }
}