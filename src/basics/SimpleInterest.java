package basics;

public class SimpleInterest {
    static void main() {
        double principal=50_000;
        double rate=7.0;
        double time=3;

        double si=principal*rate*time/100;
        double amount=si+principal;

        IO.println("The simple interest is ="+si);
        IO.println("The total amount is ="+amount);

    }
}
