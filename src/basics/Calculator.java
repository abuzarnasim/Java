package basics;
import java.util.Scanner;

public class Calculator {
    static int add(int a ,int b){return a+b;}
    static int subtract(int a ,int b){return a-b;}
    static int multiply(int a ,int b){return a*b;}

    static double divide(int a ,int b){
        if(b==0)
        {
            System.out.println("Cannot divide by 0");
            return 0;
        }
        return (double)a/b;
    }

    static void main() {
        Scanner sc=new Scanner(System.in);
        int a,b;
        System.out.print("Enter two numbers=");
        a=sc.nextInt();
        b=sc.nextInt();

        System.out.println(a+" + "+b+"="+add(a,b));
        System.out.println(a+" - "+b+"="+subtract(a,b));
        System.out.println(a+" * "+b+"="+multiply(a,b));
        System.out.println(a+" / "+b+"="+divide(a,b));

        sc.close();
    }
}
