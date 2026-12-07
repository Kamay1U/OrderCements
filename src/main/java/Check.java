import java.util.List;

public class Check {


    String companyName;
    double sum;

    public Check(String companyName, double sum) {
        this.companyName = companyName;
        this.sum = sum;
    }
    public String getCompanyName() {
        return companyName;
    }

    public double getSum() {
        return sum;
    }
    @Override
    public String toString() {
        return "Название компании: " + companyName
                + ", суммарная стоимость: " + sum;
    }



}





















//    public void check(List<Order> sortedOrders) {
//        for (int i = 0; i < sortedOrders.size(); i++) {
//
//            sortedOrders.get(i);
//
//            discount =- 5;
//
//
//        }



