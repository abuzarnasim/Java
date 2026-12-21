package basics;

import java.util.Scanner;

public class EvenOdd {
    static void main() {
        int num;
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a number=");

        num=sc.nextInt();

        if(num%2==0)
        {
            System.out.println("Number is even");
        }
        else{
            System.out.println("Number is odd");
        }
        sc.close();
    }
}
