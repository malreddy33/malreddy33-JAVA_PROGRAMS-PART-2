public class try_catch_errorhandling {
    public static void main(String[] args){
        try{
            int[] arr={1,2,3,6,5,4};
            System.out.println(arr[10]);
        }

        
        catch(Exception e){
            System.out.println("error occured");
        }
    }
    
}
