public class Bank{
    public static void main(String[] args){

        BankAccount account1 = new BankAccount();
        account1.balance = -1; 
    }
}

public class BankAccount{
    public double balance;
    public String ID;

}

///
public class Bank{
    public static void main(String[] args){

        BankAccount account1 = new BankAccount();
        account1.balance = -1; // No longer works thanks to encapsulation 
    }
}

public class BankAccount{
    private double balance;
    private String ID;

    // Getters
    public double getBalance(){
        return balance;
    }
    public String getID(){
        return ID;
    }

    public void deposit(double amount){
        if(amount >=0){
            balance += deposit;
        }
    }

    public void withdraw(double amount){
        if(amount > 0 && amount <= balance){
            balance -= amount;
        }
    }
}