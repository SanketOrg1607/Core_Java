import java.util.Arrays;
import java.util.List;
public class CountTheNumberOfElement4 {
    public static void main(String[] args)
    {
        List<Integer> list = Arrays.asList(10,20,30);
        long count = list.stream()
            .count();
        System.out.println(count);
    }
    
}
