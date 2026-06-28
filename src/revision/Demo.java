package revision;
import java.util.ArrayList;
import java.util.List;

public class Demo {

    public static void main(String[] args) {

        List<Integer> emp_salary = new ArrayList<>();

        emp_salary.add(25000);
        //emp_salary.add(40000.50f);
        //emp_salary.add("Ten Thousands");
        emp_salary.add(35000);
        emp_salary.add(25000);
      //emp_salary.add("Jay");

        System.out.println(emp_salary);

        System.out.println(emp_salary.get(1));

        emp_salary.add(2, 55555);

        System.out.println(emp_salary);

        emp_salary.set(0, 28000);

        System.out.println(emp_salary);
    }
}

