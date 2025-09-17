import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class CatalogService {
    // Esercizio #1
    public List<Product> getBooksOver100(List<Product> products) {
        return products.stream()
                .filter(p -> "Books".equalsIgnoreCase(p.getCategory()) && p.getPrice() > 100)
                .collect(Collectors.toList());
    }

    // Esercizio #2
    public List<Order> getOrdersWithBabyProducts(List<Order> orders) {
        return orders.stream()
                .filter(order -> order.getProducts().stream()
                        .anyMatch(product -> "Baby".equalsIgnoreCase(product.getCategory())))
                .collect(Collectors.toList());
    }

    // Esercizio #3
    public List<Product> getBoysProductsWithDiscount(List<Product> products) {
        return products.stream()
                .filter(p -> "Boys".equalsIgnoreCase(p.getCategory()))
                .map(p -> new Product(p.getId(), p.getName(), p.getCategory(), p.getPrice() * 0.9))
                .collect(Collectors.toList());
    }

    // Esercizio #4
    public List<Product> getProductsOrderedByTier2BetweenDates(List<Order> orders) {
        LocalDate start = LocalDate.of(2021, 2, 1);
        LocalDate end = LocalDate.of(2021, 4, 1);
        return orders.stream()
                .filter(order -> order.getCustomer() != null && order.getCustomer().getTier() == 2)
                .filter(order -> !order.getOrderDate().isBefore(start) && !order.getOrderDate().isAfter(end))
                .flatMap(order -> order.getProducts().stream())
                .distinct()
                .collect(Collectors.toList());
    }
}
