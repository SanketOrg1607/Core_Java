import java.util.Arrays;
import java.util.List;
public class FindTheFirstElementInList8 {
    public static void main(String[] args)
    {
        List<Integer> list = Arrays.asList(10,20,30);
        int first = list.stream()
            .findFirst()
            .orElse(null);
        System.out.println(first);
    }   
}
