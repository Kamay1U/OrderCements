
import java.security.PublicKey;
import java.util.*;


public class Algoritm {


    public List<Order> sortOrders(List<Order> order) {

        List<Order> sortedOrders = order.stream()
                .sorted(Comparator.comparing(Order::getDateTime))
                .toList();


        return sortedOrders;

    }
//    public List<Order> sort(List<Order> sortedOrders){
//        Algoritm alg = new Algoritm();
//        List<Order> a;
//        List<Order> a = alg.sortOrders(orders);

//         return sortedOrders;

    public Map<String, Double> calculate(List<Order> sortedOrders) {
//        List<Order> sortedOrders = List.of();
        Map<String, Double> calculate = new HashMap<>();


        for (int i = 0; i < sortedOrders.size(); i++) {
            int quantity = sortedOrders.get(i).getQuantity();
            String companyName = sortedOrders.get(i).getNameCompany();
            double numberDiscount = (50 - i * 5)/100.00;

            if (numberDiscount <= 0) {
                numberDiscount = 0;
            }
            double sum = quantity  * 10 *  (1 - numberDiscount);

            calculate.merge(companyName, sum, Double:: sum);


        }


        return calculate;



    }

}

//количество кг × цена за кг × (1 − скидка)


//            for (int i = 0; i < sortedOrders.size(); i++) {
//                System.out.println(sortedOrders.get(i).getQuantity());
//            }












