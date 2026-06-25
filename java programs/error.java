/*public class error
{
    public static void recursiveMethod()
    {
        recursiveMethod();
    }
    public static void main(String[] args) {
        recursiveMethod();
    }

}*/
import java.util.*;
public class error{
    List<byte[]> list = new ArrayList<>();
    while (true)
    {
        byte[] data = new byte[1024 *1024];
        list.add(data);
        System.out.println("Added 1mb,total objects:"+list.size());
    }
}