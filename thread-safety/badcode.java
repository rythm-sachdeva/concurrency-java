import java.lang.InterruptedException;



public class BankAccount{

private int balance = 100;

public void withdraw(int amount){
if(balance >= amount){
balance = balance - amount;
System.out.println("Withdraw amount" + balance + "from account" );
}
else
{
System.out.println("Insufficient balance");
}

}

public static void main(String[] args) throws InterruptedException{
BankAccount account = new BankAccount();

Thread t1 = new Thread(()->account.withdraw(800));
Thread t2 = new Thread(()->account.withdraw(800));

t1.start();
t2.start();

t1.join();
t2.join();


System.out.println("Final balance:" + account.balance); 
}


}
