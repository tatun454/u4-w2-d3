import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // prodotti di esempio
        Product p1 = new Product(1L, "Java Book", "Books", 120.0);
        Product p2 = new Product(2L, "Baby Toy", "Baby", 30.0);
        Product p3 = new Product(3L, "Boys T-shirt", "Boys", 25.0);
        Product p4 = new Product(4L, "Novel", "Books", 80.0);
        Product p5 = new Product(5L, "Boys Shoes", "Boys", 60.0);

        List<Product> products = Arrays.asList(p1, p2, p3, p4, p5);

        // clienti
        Customer c1 = new Customer(1L, "Mario Rossi", 2);
        Customer c2 = new Customer(2L, "Anna Bianchi", 1);

        // ordini
        Order o1 = new Order(1L, "delivered", LocalDate.of(2021, 2, 10), LocalDate.of(2021, 2, 15), Arrays.asList(p1, p3), c1);
        Order o2 = new Order(2L, "pending", LocalDate.of(2021, 3, 5), LocalDate.of(2021, 3, 10), Arrays.asList(p2, p5), c1);
        Order o3 = new Order(3L, "delivered", LocalDate.of(2021, 1, 20), LocalDate.of(2021, 1, 25), Arrays.asList(p4), c2);
        List<Order> orders = Arrays.asList(o1, o2, o3);

        CatalogService service = new CatalogService();

        // Esercizio 1
        System.out.println("Prodotti Books con prezzo > 100:");
        service.getBooksOver100(products).forEach(p -> System.out.println(p.getName()));

        // Esercizio 2
        System.out.println("\nOrdini con prodotti Baby:");
        service.getOrdersWithBabyProducts(orders).forEach(o -> System.out.println("Ordine " + o.getId()));

        // Esercizio 3
        System.out.println("\nProdotti Boys con sconto 10%:");
        service.getBoysProductsWithDiscount(products).forEach(p -> System.out.println(p.getName() + " - Prezzo scontato: " + p.getPrice()));

        // Esercizio 4
        System.out.println("\nProdotti ordinati da clienti tier 2 tra 01-Feb-2021 e 01-Apr-2021:");
        service.getProductsOrderedByTier2BetweenDates(orders).forEach(p -> System.out.println(p.getName()));
    }
}

