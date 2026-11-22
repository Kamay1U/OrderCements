
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) throws IOException {
        FileService fileService = new FileService();

        List<Order> orders = fileService.readOrders();

        for (Order order : orders) {
            System.out.println(order);
        }
        System.out.println("_".repeat(300));
        Algoritm alg = new Algoritm();

        System.out.println();

        System.out.println(alg.sortOrders(orders));
//        System.out.println(alg.sortOrders(orders).size());
//
        System.out.println(alg.sortOrders(orders).get(2));
        System.out.println(alg.sortOrders(orders).get(12));
        System.out.println("Стоимость итоговая с учетом скидки: "+ alg.calculate(orders));

        Map<String, Double> sortedOrders =  alg.calculate(orders);
        fileService.writeOrders(sortedOrders);






        }

    }

