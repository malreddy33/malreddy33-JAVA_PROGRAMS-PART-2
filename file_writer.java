import java.io.*;
public class file_writer {
    public static void main(String args[]) throws IOException
    {
        try
        {
        FileWriter file = new FileWriter("practicetext.txt");
        BufferedWriter update = new BufferedWriter(file);
        update.write("Hi nikhil");
        update.newLine();
        update.write("Hi Mithun");
        update.close();

        /*FileReader file1 = new FileReader("RRR.txt");
        BufferedReader b1 = new BufferedReader(file1);
        String str;
        while((str = b1.readLine()) != null)
        {
            System.out.println(str);
        }*/

            
        }
        catch(IOException e)
            {
                System.out.println("Exception");
            }
            System.out.println("File Created");
    }
}
