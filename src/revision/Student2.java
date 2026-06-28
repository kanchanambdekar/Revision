package revision;

import java.util.ArrayList;
import java.util.List;

public class Student2{

    public static void main(String[] args) {

        List<Student> student1 = new ArrayList<>();

        student1.add(new Student(101, "Kanchan", 85.5));
        student1.add(new Student(102, "vaishnavi", 90.0));
        student1.add(new Student(103, "Priya", 78.5));
        student1.add(new Student(101, "sonu", 99.5));
        student1.add(new Student(101, "Kiran", 76.5));

        System.out.println(student1);
        System.out.println("----------------------");

        
        for (int i = 0; i < student1.size(); i++) {
            System.out.println(student1.get(i).getName());
        }

        System.out.println("----------------------");

        
        for (Student obj : student1) {
            System.out.println(obj.getName());
        }
        
    }

    }
