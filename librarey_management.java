class Books{
    String name;
    String Book;
    int id;

    Books(String name,String Book,int id){
        System.out.println(Book+" "+name+" "+id);
    }
}

public class librarey_management {
    public static void main(String[] args){
        Books obj=new Books("yes","java",5);
    }
    
}
