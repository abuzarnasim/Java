package basics;
import java.util.Scanner;
public class ArraySum {
    static void main() {
        int []arr=new int[5];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 5 numbers:");

        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }

        int sum=0;

        for(int a:arr)
        {
            sum+=a;
        }

        System.out.println("The sum of 5 numbers is="+sum);
        System.out.println("The average of 5 numbers is="+(double)sum/arr.length);

        sc.close();
    }
}
