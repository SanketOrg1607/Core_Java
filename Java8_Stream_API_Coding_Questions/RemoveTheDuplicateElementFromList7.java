import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveTheDuplicateElementFromList7 {
    public static void main(String[] args)
    {
        List<Integer> list = Arrays.asList(10,10,20,30,30,40,50);
        
        Set<Integer> added = new HashSet<>();

        List<Integer> uniqueList = list.stream()
            .filter(n -> added.add(n))
            .collect(Collectors.toList());
        System.out.println(uniqueList);
    }
    
}
