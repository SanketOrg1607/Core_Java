import java.util.Arrays;
import java.util.List;

public class FindTheMaximumElement2 {
    public static void main(String[] args)
    {
        List<Integer> list = Arrays.asList(20,50,70);
        long max = list.stream()
            .mapToInt(Integer::intValue)
            .max()
            .orElse(0);
        System.out.println(max);
    }
    
}
