/*public class main{
    public static void main(String[]args){
        project.com.hari.math.BankAccount b= new project.com.hari.math.BankAccount();
       
        b.deposit (1000);
        b.withdraw (500);
        System.out.println(b.getbalance());
    }
}*/

/*public class main
{
    public static void main(String[] args) {
        int balance = 5000;
    try
    {
        withdraw(balance,6000);
    }
    catch(Exception e)
    {
        System.out.println(e.getMessage());
    }
    
}
static void withdraw(int balance,int amount)
     throws Exception {
        if(amount>balance)
        {
            throw new Exception("Insufficient balance");
        }
        System.out.println("withdraw successful");
     }
}*/
 import java.io.FileReader;
 import java.io.IOException;

 /*class main
 {
    void readFile()throws IOException
    {
        FileReader file = new FileReader("test.txt");
        BufferedReader br = new BufferedReader(file);

        System.out.println(br.readLine());
    }

    public static void main(String[]args)
    {
        main obj = new main();
        try{
            obj.readFile();
        }
        catch (IOException e)
        {
            System.out.println("Exceptional handling:"+e);
        }
    }
 }*/
/*class main{
    void process() throws IOException,ArithmeticException{
        FileReader file = new FileReader("test.txt");
        int result = 10/0;

    }
     public static void main(String[]args)
    {
        main obj = new main();
        try{
            obj.process();
        }
        catch (IOException | ArithmeticException e)
        {
            System.out.println("Exceptional handling:"+e);
        }
    }
}*/
/*class main{
    void method1() throws IOException{
        method2();
    }
     void method2() throws IOException{
        method3();
    }
     void method3() throws IOException{
        throw new IOException("file error occured");
    }
    public static  void main(String[]args)
    {
        main obj = new main();

        try{
            obj.method1();

        }catch(IOException e)
        {
            System.out.println("caught in main:"+e.
            getMessage());
        }
    }

}*/
class main{
    void checkAge(int age) throws Exception{
        if(age<18)
        {
            throw new Exception ("not eligible");
        }
        else{
            System.out.println("eligible to vote");
        }
    }
    public static void main(String[] args) {
         main obj = new main();

        try{
            obj.checkAge(18);

        }catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}