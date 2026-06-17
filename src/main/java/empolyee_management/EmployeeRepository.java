package empolyee_management;

import org.hibernate.Session;

import java.security.spec.ECField;

public class EmployeeRepository {



    public Employee addEmp(String name , String email , String department  , double salary) {

        Session session = HibernateUtil.getSessino();

        Employee emp = new Employee(name , email , department , salary);
        try {

            session.beginTransaction();


            session.persist(emp);
            session.getTransaction().commit();
            System.out.println("Employee added");

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            session.close();
        }
        if (emp == null) {
            return null;
        }
        System.out.println(emp.getID());
        return emp;



    }

    public Employee findEmp(int id) {

        Session session = HibernateUtil.getSessino();

        Employee emp = null;

        try {
            session.beginTransaction();
            emp = session.find(Employee.class , id);

            if (emp != null) {
                session.getTransaction().commit();
                System.out.println(emp);
            }else {
                System.out.println("Emp not found!!!!!!");
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            session.close();
        }

        return emp;

    }

    public  void updateEmp(long id , String updateDept) {
        Session session = HibernateUtil.getSessino();

        try {
            session.beginTransaction();
            Employee emp = session.find(Employee.class , id);

            if (emp != null) {
                emp.setDepartment(updateDept);
                session.getTransaction().commit();
            }else {
                System.out.println("emp not found");
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            session.close();
        }
    }

    public  void deleteEmp(long id) {

        Session session = HibernateUtil.getSessino();

        try {
            session.beginTransaction();
            Employee emp = session.find(Employee.class , id);

            if (emp != null) {
                session.remove(emp);
                session.getTransaction().commit();
                System.out.println("Employee deleted");
            }else {
                System.out.println("Employee didnt found");
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            session.close();
        }

    }



}