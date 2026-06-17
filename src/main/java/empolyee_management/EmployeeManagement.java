package empolyee_management;

import java.util.Scanner;

public class EmployeeManagement {
    public static void main(String[] args) {
        EmployeeRepository repo = new EmployeeRepository();

        Scanner sc = new Scanner(System.in) ;
        int option = sc.nextInt();

        switch (option) {
            case 1:
                System.out.print("String name: ");
                String name = sc.next();
                System.out.print("email: ");
                String x = sc.next();
                System.out.println("Department: ");
                String dept = sc.next();
                System.out.print("Salary: ");
                double salary = sc.nextDouble();
                repo.addEmp(name , x , dept , salary);
                break;

            case 2:
                System.out.print("ID: ");
                int id = sc.nextInt();
                repo.findEmp(id);
                break;

            case 3:
                System.out.println("ID: ");
                int idTodelete = sc.nextInt();
                repo.deleteEmp(idTodelete);
                break;

            default:
                System.out.println("Invalid");
        }



    }
}
