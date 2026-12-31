package oop;

class Book
{
    private final String title;
    private final String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void display()
    {
        System.out.println("Title is "+title+" Author is "+author+" Price is "+price);
    }

    public void applyDiscount(double percent)
    {
        if(percent<0 || percent>100)
        {
            System.out.println("Invalid percent");
            return;
        }
        price=price-(percent/100*price);
    }
}
public class BookDemo {
    static void main() {
        Book b=new Book("Harry Potter","JK Rowling",1000);
        b.display();
        b.applyDiscount(25);
        b.display();
    }
}
