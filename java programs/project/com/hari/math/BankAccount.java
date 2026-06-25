package project.com.hari.math;

public class BankAccount {
    int balance;
    public void deposit(int amount)
    {
        if(amount>=0)
        {
            balance+=amount;
        }
    }
    public void withdraw(int amount)
    {
        if(balance>=amount)
        {
            balance-=amount;
        }
        else{
            System.out.println("insufficient balance");
        }
    }
    public int getbalance()
    {
        return balance;
    }
    
}
