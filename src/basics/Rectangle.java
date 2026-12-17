package basics;

public class Rectangle {
    static void main() {
        double length=12;
        double breadth=7;

        double perimeter=2*(length+breadth);
        double area=length*breadth;

        IO.println("The perimeter of rectangle is="+perimeter+"cm and the area is="+area+"cm²");
    }
}
