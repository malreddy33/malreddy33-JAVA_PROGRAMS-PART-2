import java.util.*;
import java.util.function.*;
//import java.util.function.Supplier.*;
public class function_Supplier {
    public static void main(String[] args){
        Supplier<String> vada=()->"yaho.........";

        System.out.println(vada.get());
    }
    
}
