package oop;

import java.util.ArrayList;
import java.util.List;

class Student
{
    private String name;
    private int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public void display()
    {
        System.out.println(name+" "+marks);
    }
}
public class StudentDemo {
    static void main() {
       List<Student> students=new ArrayList<>();
       students.add( new Student("Ayman",500));
       students.add( new Student("Maaham",600));
       students.add( new Student("Asfahan",400));
       students.add( new Student("Hamza",300));

        for(Student s:students)
        {
            s.display();
        }
    }
}
