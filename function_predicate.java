import java.util.function.Predicate;

public class function_predicate {
    public static void main(String[] args){
        Predicate<String> isLong=s->s.length()>5;

        System.out.println(isLong.test("malreddy"));
        System.out.println(isLong.test("mal"));

    }
    
}
