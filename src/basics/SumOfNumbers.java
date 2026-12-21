package basics;

public class SumOfNumbers {
    static void main() {
        int sum=0;
        int i=1;

        while(i<=100)
        {
            sum+=i;
            i++;
        }

        System.out.println("Sum of first 100 numers is="+sum);
    }
}
