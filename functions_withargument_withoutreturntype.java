public class functions_withargument_withoutreturntype {
    static void dog(String name,int n){
        System.out.println(name+" "+n);
    }

    static void pilli(int n1,int n2,int n3){
        
        int c=n1+n2-n3;
        System.out.println("value: "+c);
    }

    public static void main(String[] args){
        dog("siva",5);
        pilli(10,20,9);
        
    }
}
