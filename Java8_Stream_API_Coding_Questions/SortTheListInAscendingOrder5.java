import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortTheListInAscendingOrder5 {
    public static void main(String[] args)
    {
        List<Integer> list = Arrays.asList(10,20,5,60);
        List<Integer> sortedList = list.stream() 
            .sorted((a,b) -> a.compareTo(b))
            .collect(Collectors.toList());
        System.out.println(sortedList);
    } 
}
