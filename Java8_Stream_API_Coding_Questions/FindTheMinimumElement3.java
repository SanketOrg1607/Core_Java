import java.util.Arrays;
import java.util.List;

public class FindTheMinimumElement3 {
    public static void main(String[] args)
    {
        List<Integer> list = Arrays.asList(10,20);
        int min = list.stream()
            .mapToInt(Integer::intValue)
            .min()
            .orElse(0);
        System.out.println(min);
    }
    
}
