/*import java.util.*;
public class Demo{
    public static void main(String[] args) {
        List<Integer> a = Arrays.asList(1,2,2,3,4,4,5);
        Set<Integer> b=new HashSet<>(a);
        System.out.println("Unique:"+b);
    }

}*/
/*import java.util.*;
public class Demo{
    public static void main(String[] args) {
    Set<String> emails = new HashSet<>();

    emails.add("a@gmail.com");
     emails.add("b@gmail.com");
      emails.add("a@gmail.com");

      if(emails.size()<3){
        System.out.println("Duplicate email found")
;      }

    }
} */
/*import java.util.*;
public class Demo{
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Amol","Rahul","Ankita","Arav");
        names.stream().filter(name -> name.startsWith("A"))
        .forEach(System.out::println);
    }
}*/
/*import java.util.*;
public class Demo{
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Amol","Rahul","Ankita","Arav");
        names.stream().filter(name -> name.endsWith("l"))
        .forEach(System.out::println);
    }
}*/
import java.util.*;
public class Demo{
    public static void main(String[] args) {
        List<Integer> num = Arrays.asList(10,20,70,30,40,50);
        num.stream().sorted()
        .forEach(System.out::println);
    }
}
