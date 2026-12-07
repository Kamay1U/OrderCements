//import java.io.IOException;
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//
//public class FileServiceAdapter implements Reading{
//    private FileService reader = new FileService();
//
//    @Override
//    public List<Order> read() throws IOException {
//        List<Order> orders = new ArrayList<>();
//        for (Order line : reader.readOrders()) {   // зовём чужой метод
//            String[] parts = line.split("#");
//            LocalDateTime dateTime = LocalDateTime.parse(parts[0]);
//            String nameCompany = parts[1];
//            int quantity = Integer.parseInt(parts[2]);
//
//            orders.add(new Order(nameCompany, quantity, dateTime)); // переводим в наш формат
//        }
//        return orders;
//    }
//}
