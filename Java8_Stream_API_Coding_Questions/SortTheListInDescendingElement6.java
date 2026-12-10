import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
public class SortTheListInDescendingElement6 {
    public static void main(String[] args)
    {
        List<Integer> list = Arrays.asList(10,70,20);
        List<Integer>  sortedList = list.stream()
            .sorted((a,b) -> b.compareTo(a))
            .collect(Collectors.toList());
        System.out.println(sortedList);
    }
}