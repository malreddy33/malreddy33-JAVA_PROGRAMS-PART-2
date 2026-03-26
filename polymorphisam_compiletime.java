public class polymorphisam_compiletime {
    static int add(int a,int c,int d){
        int b=a*c*d;
        return b;

    }

    static void  add(String m,String n){
        System.out.println(m+" "+n);
    }

    static int add(int a,int z){
        return a+z;
        
    }

    public static void main(String[] args){
        System.out.println(add(1,2,3));
        add("jaggu","chenna");
        System.out.println(add(10,29));
    }
}
