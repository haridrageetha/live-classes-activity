/*class Box<T>
{
    private T value;
    public void setValue(T value){
        this.value=value;
    }

    public T getValue()
    {
        return value;
    }
}
    public class MainG{
        public static void main(String[] args)
        {
            Box<String>  stringBox = new Box<>();
            stringBox.setValue("Hello");
            System.out.println(stringBox.getValue());
            Box<Integer> intBox=new Box<>();
            intBox.setValue(100);
            System.out.println(intBox.getValue());
        }
    }*/

/*class Calculator<T extends Number>
{
    public double square (T num)
    {
        return num.doubleValue()* num.doubleValue();
    
    }
}
public class MainG{
    public static void main(String[] args) {
        Calculator<Integer> calc = new Calculator<>();
        System.out.println(calc.square(5));
    }
}*/
/*public class MainG
{
    public static void printList(List<?>list) {
        for (Object obj : list)
        {
            System.out.println(obj);
        }
    }
    public static void main (String[] args)
    {
        List<Integer> list1=Arrays.asList(1,2,3);
        List <String> list2=Arrays.asList("A","B","C");

        printList(list1);
        printList(list2);
    }
}*/
/*public class MainG
{
    public static double sum(List<? extends Number> list) {
        double total =0.0;
        for(Number n  :list)
        {
            total+= n.doubleValue();

        }
        return total;
        
    }
    public static void main(String[]args)
    {
        List<Integer> intList = Arrays.asList(10,20);
        List<Double> doubList = Arrays.asList(1.5,2.5);

        System.out.println(sum(intList));
        System.out.println(sum(doubList));
    }
}*/

import java.util.*;
public class MainG
{
    public static void main(String[]args)
    {
        List<Number> a = new ArrayList<>();
        List<Object> o = new ArrayList<>();
        addNumbers(a);
        addNumbers(o);

        System.out.println(a);
        System.out.println(o);
    }
    public static void addNumbers(List<?super Number>list)
    {
        list.add(10);
        list.add(20.5);
    }
}
