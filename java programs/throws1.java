/*import  java.io.*;

public class throws1
{
    public static void readFile() throws IOException {
        FileReader file = new FileReader("test.txt");
        BufferedReader br = new BufferedReader(file);
        String line;
        while((line=br.readLine())!=null)
        {
            System.out.println(line);
        }
    }
    public static void main(String[] args)
    {
        try
        {
            readFile();
        }
        catch(IOException e)
        {
            System.out.println("Handled IOException"+e.getMessage());
        }
        
    }
}*/

public class throws1{
    public static void main(String[] args) {
        int age = 15;
        if(age<18)
        {
            throw new ArithmeticException("not eligible to vote");
        }
        System.out.println("eligib le to vote");
    }
}