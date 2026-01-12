package connectionOb;


import model.entity.Customer;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    public static SessionFactory sessionFactory;
    private HibernateUtil(){}
    public static SessionFactory getSessionFactory(){
        if (sessionFactory == null) {
            Configuration configuration = new Configuration();
            configuration.configure();
            configuration.addAnnotatedClass(Customer.class);
            sessionFactory = configuration.buildSessionFactory();
        }

        return sessionFactory;
    }
}
