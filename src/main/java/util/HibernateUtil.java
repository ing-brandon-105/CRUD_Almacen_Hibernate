package util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    static {

        try {

            /*
             Cargamos el archivo desde el classpath
             usando el ClassLoader
            */
            Configuration configuration = new Configuration();

            configuration.configure(
                HibernateUtil.class.getClassLoader()
                .getResource("hibernate.cfg.xml")
            );

            sessionFactory = configuration.buildSessionFactory();

            System.out.println("Hibernate configurado correctamente");

        } catch (Throwable ex) {

            System.err.println("Error al crear SessionFactory: " + ex);

            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {

        return sessionFactory;

    }

}

   