import  java.io.*;

public class Ex1
{

    public static void main(String[] args)
    {
        String filepath ="test.txt";
    
        try(BufferedReader br = new BufferedReader(new FileReader(filepath)))

        {
           String line;
        while((line=br.readLine())!=null)
        {
            System.out.println(line);
        }
        }
        catch(IOException e)
        {
            System.out.println("Handled IOException"+e.getMessage());
        }
        finally{
            System.out.println("it always executes");
        }
        
    }
}