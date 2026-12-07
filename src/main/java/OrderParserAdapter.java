import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static jdk.internal.org.jline.utils.InfoCmp.Capability.lines;

public class OrderParserAdapter implements ParserAdapter {
    private OrderParser parsers = new OrderParser();


    @Override
    public Order parseOrder(String line) {



        String replaced = line.replace("//|", "#");
        parsers.parseOrder(replaced);


        return parseOrder(replaced);
    }
}





