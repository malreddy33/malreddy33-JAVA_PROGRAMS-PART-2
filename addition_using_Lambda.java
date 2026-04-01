interface A{
    void sum(int a, int b);
}

public class addition_using_Lambda {
    public static void main(String[] args){
        A obj=(a,b)->System.out.println(a+b);
        obj.sum(10,20);

         



    }


} 