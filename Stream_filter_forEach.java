import java.util.*;
//import java.util.stream.*;

public class Stream_filter_forEach {
    public static void main(String[] args){
        List<Integer> lavda=new ArrayList<>();
        lavda.add(10);
        lavda.add(20);
        lavda.add(30);
        lavda.add(40);
        lavda.add(50);
        lavda.add(60);
        lavda.add(70);
 
        lavda.stream()
             .filter(n->n>30)
             .forEach(n->System.out.print(n+" "));


    }
}
