package basics;
import java.util.Scanner;

public class VotingEligibility {
    static void main() {
        int age;
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter the age=");
        age=sc.nextInt();

        if(age>=18)
        {
            System.out.println("You are eligible to vote.");
        }
        else{
            System.out.println("You are not eligible to vote");
        }
    }
}
