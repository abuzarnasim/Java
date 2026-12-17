package basics;
import java.util.Scanner;

public class ShopBill {
    static void main() {
        double price;
        int quantity;
        double gstRate=0.18;

        Scanner input=new Scanner(System.in);

        System.out.print("Enter the price of one item=");
        price=input.nextDouble();
        System.out.print("Enter the number of quantity=");
        quantity= input.nextInt();

        double subtotal=quantity*price;
        double gst=subtotal*gstRate;
        double total=subtotal+gst;

        System.out.printf("Subtotal: %.2f%n", subtotal);
        System.out.printf("GST (18%%): %.2f%n", gst);
        System.out.printf("Total: %.2f%n", total);

        input.close();
    }
}
