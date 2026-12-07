
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.toList;

public class FileService {

    public List<Order> readOrders() throws IOException {
        List<String> lines = Files.readAllLines(
                Path.of("D:\\JAVAproject\\TestCement\\untitled")
        );

        List<Order> orders = new ArrayList<>();
        OrderParser parser = new OrderParser();

        for (String line : lines) {
            Order orderItem = parser.parseOrder(line);
            orders.add(orderItem);
        }


        return orders;
    }
    public void writeOrders(List<Check> sortedOrders) throws IOException{
        List<String> lines = sortedOrders.stream()
                .map(Check::toString)
                .toList();
        Files.write(Path.of("sorted_orders.txt"), lines);
    }
}
