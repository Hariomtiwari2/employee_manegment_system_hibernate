package empolyee_management;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static  SessionFactory sf ;

    static {
        try {
            sf = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Employee.class)
                    .buildSessionFactory();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static Session getSessino() {
        return sf.getCurrentSession();
    }

      public static void close() {
        sf.close();
      }

}
