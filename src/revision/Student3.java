package revision;

import java.util.ArrayList;
import java.util.List;

public class Student3 {

    public static void main(String[] args) {

        List<Student> db = new ArrayList<>();

        db.add(new Student(1, "Uday", 85));
        db.add(new Student(2, "Yash", 90));
        db.add(new Student(3, "Amit", 78));
        db.add(new Student(4, "Jay", 88));
        db.add(new Student(5, "Rohit", 92));

        System.out.println(db);

        System.out.println("----------------------");

        // Normal for loop
        for (int i = 0; i < db.size(); i++) {
            System.out.println(db.get(i).getName());
        }

        System.out.println("----------------------");

        // Enhanced for loop (for-each)
        for (Student obj : db) {
            System.out.println(obj.getName());
        }
    }
}
