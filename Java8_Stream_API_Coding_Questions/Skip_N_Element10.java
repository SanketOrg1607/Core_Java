import java.util.List;
import java.util.stream.Collectors;
import java.util.Arrays;
public class Skip_N_Element10 {
    public static void main(String[] args)
    {
        int n = 1;
        List<Integer> list = Arrays.asList(10,20,30);
        List<Integer> list2 = list.stream()
            .skip(n)
            .collect(Collectors.toList());
        System.out.println(list2);
    }
    
}
