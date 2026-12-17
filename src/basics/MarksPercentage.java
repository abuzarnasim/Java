package basics;
import java.util.Scanner;
public class MarksPercentage {
    static void main() {
        int subject1;
        int subject2;
        int subject3;
        int subject4;
        int subject5;

        Scanner input=new Scanner(System.in);

        System.out.println("Enter the marks of subject 1=");
        subject1=input.nextInt();

        System.out.println("Enter the marks of subject 2=");
        subject2=input.nextInt();

        System.out.println("Enter the marks of subject 3=");
        subject3=input.nextInt();

        System.out.println("Enter the marks of subject 4=");
        subject4=input.nextInt();

        System.out.println("Enter the marks of subject 5=");
        subject5=input.nextInt();

        int total=subject1+subject2+subject3+subject4+subject5;
        double average=total/5.0;
        double percentage=total*100.0/500;

        System.out.println("The total marks="+(double)total);
        System.out.println("The average marks="+average);
        System.out.println("The percentage marks="+percentage);

        input.close();
    }
}
