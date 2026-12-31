package oop;

class Rectangle
{
    private double length;
    private double breadth;

    public Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public double perimeter(){return 2*(length+breadth);}
    public double area(){return length*breadth;}
}
public class RectangleDemo {
    static void main() {
        Rectangle r=new Rectangle(20,30);
        System.out.println(r.area());
        System.out.println(r.perimeter());
    }
}
