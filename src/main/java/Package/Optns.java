package Package;
import org.hibernate.Session;
import org.hibernate.Transaction;
public class Optns {
	public void insertEmployee(Employee emp) {
      Session session = HibernateUtil.getSessionFactory().openSession();
      Transaction tx = session.beginTransaction();
      session.persist(emp);
      tx.commit();session.close();
      System.out.println("Employee Inserted");
    }
    public void getEmployee(int id) {
      Session session = HibernateUtil.getSessionFactory().openSession();
      Employee emp = session.get(Employee.class, id);
       if (emp != null) {
            System.out.println(emp);
        } else {
            System.out.println("Employee Not Found");
        }
        session.close();
    }
public void updateEmployee(int id, String name, double salary) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Employee emp = session.get(Employee.class, id);

        if (emp != null) {

            emp.setName(name);
            emp.setSalary(salary);

            session.update(emp);

            System.out.println("Employee Updated");

        } else {
            System.out.println("Employee Not Found");
        }

        tx.commit();

        session.close();
    }

    
    public void deleteEmployee(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Employee emp = session.get(Employee.class, id);

        if (emp != null) {

            session.delete(emp);

            System.out.println("Employee Deleted");

        } else {
            System.out.println("Employee Not Found");
        }

        tx.commit();

        session.close();
    }


}
