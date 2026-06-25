public class Unchecked_Exception{
    public static void main(String[]args){
    try
    {
        int arr[]=new int[2];
        arr[3] =10;
    }catch(ArrayIndexOutOfBoundsException a)
    {
        System.out.println(" Array Index out of bound exception");
    }
    try
    {
        String str = null;
        System.err.println(str.length());
    }
    catch(NullPointerException ne)
    {
        System.out.println("Nullpointerexception");
    }
    try{
        int result =100/0;
        System.out.println(result);
    }catch(ArithmeticException e)
    {
        System.out.println("Arithmetic exception");
    }
}
}