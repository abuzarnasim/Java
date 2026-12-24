package basics;
import java.util.Scanner;
public class Factorial {
    static long factorial(int n)
    {
        if(n<0)
        {
            throw new IllegalArgumentException(" n must be 0 or more");
        }
        long fact=1;
        for(int i=1;i<=n;i++)
        {
            fact*=i;
        }
        return fact;
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        int num;
        System.out.println("Enter a number=");
        num=sc.nextInt();
        System.out.println("The factorial of "+num+" is "+factorial(num));
        sc.close();
    }
}
