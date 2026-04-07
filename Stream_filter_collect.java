import java.util.*;
import java.util.stream.*;
public class Stream_filter_collect {
    public static void main(String[] args){
        List<Integer> vada=new ArrayList<>();
        vada.add(5);
        vada.add(10);
        vada.add(20);
        vada.add(30);
        vada.add(40);
        vada.add(50);

        List<Integer> total = vada.stream()
                        .filter(n->n>2)
                        .collect(Collectors.toList());
        System.out.print(total);
    }
    
}
