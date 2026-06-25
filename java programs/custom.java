import java.io.*;
class InvalidAgeException extends Exception{
    public InvalidAgeException(String message)
    {
        super(message);
    }
    public class custom
    {
        public static void main(String[] args) {
            try{
                validateAge(16);
            
            }catch(InvalidAgeException e)
            {
                System.out.println(e.getMessage());
            }
        }
        static void validateAge(int age)throws InvalidAgeException{
            if(age<18)
            {
                throw new InvalidAgeException("Age must be bigger than 18");
                
            }
        }
    }
}

