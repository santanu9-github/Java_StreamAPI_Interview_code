import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Practice_1 {
        public static void main(String[] args) {
            List<Integer> number= Arrays.asList(2,2,3,4,4,5,6,6);
            //Remove duplicate value
            List<Integer> unique = number.stream().distinct().collect(Collectors.toList());
            System.out.println(unique);
            // print duplicate only
            Map<Integer, Long> duplicate = number.stream().collect(Collectors.groupingBy(e -> e, Collectors.counting()));
            //System.out.println(dublicate);
            duplicate.entrySet().stream().filter(entry->entry.getValue()>1).forEach(entry-> System.out.println("duplicate "+entry.getKey()));

        }
    }


