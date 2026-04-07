import java.util.*;
import java.util.function.*;
import java.util.function.Function.*;

public class function_Function {
    public static void main(String[] args){
        Function<Integer,String> convert=n->String.valueOf(n);

        int input=12345;
        String result=convert.apply(input);
        System.out.println(result+" ");
        System.out.println(result.length());
    }
    
}
