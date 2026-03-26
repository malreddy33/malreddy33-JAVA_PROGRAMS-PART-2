public class polymorphisam_runtime {
    static class animal{
        void sound(){
            System.out.println("asdfghjkloiut");

        }
    }

    static class dog extends animal{
        void sound(){
            System.out.println("vayasumela oo meladha");
            
        }
    }

    static class cat extends animal{
        void sound(){
            System.out.println("yahooooo");
        }
    }

    public static void main(String[] args){
        animal obj3=new animal();
        animal obj=new dog();
        animal obj2=new cat();

        obj3.sound();
        obj.sound();
        obj2.sound();
    } 
}
