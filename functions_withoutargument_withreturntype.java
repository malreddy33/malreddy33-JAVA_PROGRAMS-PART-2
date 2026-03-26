public class functions_withoutargument_withreturntype {
    static int car(){
        int a=10;
        int b=30;
        int c=22;
        int d=a+b+c;

        return d;
    }

    static String lab(){
        String name="jagadheesh";
        int age=25;

        return name+" "+age;



    }

    public static void main(String[] args){
        System.out.println(car());
        System.out.println(lab());
    }
}
