package Package;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class Demo {

    public static void main(String[] args) {
   Optns op = new Optns();
    Employee e1 = new Employee(1, "Sunil", 25000);
    // op.insertEmployee(e1);
    // op.getEmployee(1);
    // op.updateEmployee(1, "Rahul", 50000);
    op.deleteEmployee(1);

        
      
    }
}