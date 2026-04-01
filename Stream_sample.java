import java.util.*;
import java.util.stream.*;
public class Stream_sample {
    public static void main(String[] args){
        List<Integer> vada=Arrays.asList(1,5,6,8,6,4,6,7,8);
        vada.stream().forEach(System.out::print);
    }
    
}
