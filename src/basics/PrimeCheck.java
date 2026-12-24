package basics;
import java.util.Scanner;

public class PrimeCheck {
    static boolean isPrime(int n)
    {
        if(n<=1)
            return false;

        for(int i=2;i*i<=n;i++)
        {
            if(n%i==0)
                return false;
        }
        return true;
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int num;
        System.out.print("Enter the number=");
        num=sc.nextInt();
        System.out.println(isPrime(num)?num+" is a prime number":num+" is not a prime number");
        sc.close();
    }
}
