import java.io.*;
public class file_char_count {
    
    public static void main(String args[]) throws IOException
    {
        try
        {

        FileReader file = new FileReader("practicetext.txt");
        int count=0;
        int ch;

        
        while((ch = file.read()) != -1)
        {
            count++; 
        } 
        System.out.println(count);
      
        }
        catch(IOException e)
            {
                System.out.println("Error");
            }
            System.out.println("File Count");
    }
}