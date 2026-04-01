import java.util.*;
public class Array_list {
    public static void main(String[] args){
        ArrayList<Integer> value=new ArrayList<>();
        value.add(5); 
        value.add(7);
        value.add(14);
        value.add(7);

        System.out.println(value.get(1));
        System.out.println(value);

        value.remove(2);
        System.out.println(value);
        System.out.println(value.contains(1));
        Collections.reverse(value);
       // value.clear();
        System.out.println(value);

    }
    
}
