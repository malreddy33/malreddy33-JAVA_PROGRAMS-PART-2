import java.util.*;
import java.util.function.*;
import java.util.function.Consumer.*;
public class function_consumer {
    public static void main(String[] args){
        Consumer<String> vada=s->System.out.println("happy: "+s);
        //BiConsumer<String,String> vada=(s,n)->System.out.println("happy: "+s+":"+n);
        vada.accept("5");
        vada.accept("8");

    }
    
}
