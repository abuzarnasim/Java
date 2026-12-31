package oop;

class BankAccount
{
    private final String holderName;
    private int balance;

    public BankAccount(String holderName, int balance) {
        this.holderName = holderName;
        this.balance = balance;
    }

    public void deposit(int amount)
    {
        if(amount<=0)
        {
            System.out.println("Amount invalid");
            return;
        }
        balance=balance+amount;
        System.out.println("Amount deposit successfully");
    }

    public void withdraw(int amount)
    {
        if(amount<=0)
        {
            System.out.println("Amount invalid");
            return;
        }

        if(balance<amount)
        {
            System.out.println("Insufficient Balance");
            return;
        }
        balance=balance-amount;
        System.out.println("Amount withdraw successfully");
    }

    public void showBalance()
    {
        System.out.println("Total balance="+balance);
    }
}
public class BankAccountDemo {
    static void main() {
        BankAccount b=new BankAccount("Abuzar",1000);
        b.deposit(0);
        b.showBalance();
        b.withdraw(2000);
        b.showBalance();
    }
}
