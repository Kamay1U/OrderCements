
import java.security.PublicKey;
import java.util.*;


public class Algoritm {


    public List<Order> sortOrders(List<Order> order) {

        List<Order> sortedOrders = order.stream()
                .sorted(Comparator.comparing(Order::getDateTime))
                .toList();


        return sortedOrders;

    }

    public List<Check> calculate(List<Order> sortedOrders) {

        Map<String, Double> calculate = new HashMap<>();
        List<Order> sortedOrdersForCalculate = sortOrders(sortedOrders);


        for (int i = 0; i < sortedOrdersForCalculate.size(); i++) {
            double quantity = sortedOrdersForCalculate.get(i).getQuantity();
            String companyName = sortedOrdersForCalculate.get(i).getNameCompany();
            double numberDiscount = (50 - i * 5)/100.00;

            if (numberDiscount <= 0) {
                numberDiscount = 0;
            }
            Double sum = quantity  * 10 *  (1 - numberDiscount);

            calculate.merge(companyName, sum, Double:: sum);


        }
        List<Check> calculator = calculate.entrySet().stream()
                .map(entry -> new Check( entry.getKey(), entry.getValue()))
                .toList();


        return calculator;



    }

}

//количество кг × цена за кг × (1 − скидка)


//            for (int i = 0; i < sortedOrders.size(); i++) {
//                System.out.println(sortedOrders.get(i).getQuantity());
//            }












