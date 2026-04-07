import java.util.*;
//import java.util.stream.*;
public class Stream_filter_count {
    public static void main(String[] args){
        List<Integer> vada=Arrays.asList(1,2,3,4,56,7,8,5,4,4,6,67);
        

        long total = vada.stream()
                        .filter(n->n>2)
                        .count();
        System.out.print(total);
    }
    
}
