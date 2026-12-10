import java.util.List;
import java.util.Arrays;
public class FindTheSumOfElements1{
    public static void main(String[] args)
    {
        List<Integer> list = Arrays.asList(10,20,30);
        int sum = list.stream()
            .mapToInt(Integer::intValue)
            .sum();
        System.out.println(sum);
    }
}