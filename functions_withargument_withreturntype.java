public class functions_withargument_withreturntype {
    static int something(int a,int b){
        int c=a*b;
        return c;
    }

    static String name(String name,String id){
        return name+" "+id;
    }

    public static void main(String[] args){
        int z=something(10,20);
        String c=name("jagdheesh","22");
        System.out.println(z);
        System.out.println(c);
    }
}
