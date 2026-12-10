import java.util.Arrays;
import java.util.List;
public class FindTheLastElement9 {
    public static void main(String[] args)
    {
        List<Integer> list = Arrays.asList(10,20,30);
        long last = list.stream()
            .reduce((first,second) -> second)
            .orElse(null);
        System.out.println(last);
    }
    
}
