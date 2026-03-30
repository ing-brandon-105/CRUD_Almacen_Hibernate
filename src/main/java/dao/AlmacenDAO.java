package dao;

import java.util.List;

import model.Almacen;
import util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

/*
 DAO (Data Access Object)

 Esta clase se encarga de realizar todas las operaciones
 de acceso a la base de datos utilizando Hibernate.
 */
public class AlmacenDAO {

    /*
     MÉTODO INSERTAR
     Guarda un nuevo registro en la tabla almacen
     */
    public void insertar(Almacen almacen) {

        // Abrimos una sesión de Hibernate
        Session session = HibernateUtil.getSessionFactory().openSession();

        // Iniciamos una transacción
        Transaction transaction = session.beginTransaction();

        /*
         save() guarda el objeto en la base de datos.
         Hibernate genera automáticamente el SQL.
         */
        session.save(almacen);

        // Confirmamos la transacción
        transaction.commit();

        // Cerramos la sesión
        session.close();
    }

    /*
     MÉTODO LISTAR
     Obtiene todos los registros de la tabla almacen
     */
    public List<Almacen> listar() {

        // Abrimos sesión
        Session session = HibernateUtil.getSessionFactory().openSession();

        /*
         HQL (Hibernate Query Language)

         "FROM Almacen" significa:
         seleccionar todos los objetos de la entidad Almacen
         */
        List<Almacen> lista = session.createQuery("FROM Almacen", Almacen.class).list();

        // Cerramos sesión
        session.close();

        return lista;
    }

    /*
     MÉTODO ACTUALIZAR
     Modifica un registro existente
     */
    public void actualizar(Almacen almacen) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction transaction = session.beginTransaction();

        /*
         update() actualiza el registro
         correspondiente al ID del objeto
         */
        session.update(almacen);

        transaction.commit();

        session.close();
    }

    /*
     MÉTODO ELIMINAR
     Elimina un registro por ID
     */
    public void eliminar(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction transaction = session.beginTransaction();

        /*
         Primero buscamos el objeto en la base de datos
         */
        Almacen almacen = session.get(Almacen.class, id);

        /*
         delete() elimina el objeto
         */
        if (almacen != null) {
            session.delete(almacen);
        }

        transaction.commit();

        session.close();
    }

         /*
          Método para buscar un registro por su ID
        */
    public Almacen buscarPorId(int id) {

        // Abrimos sesión de Hibernate
        Session session = HibernateUtil.getSessionFactory().openSession();

        // Buscamos el objeto por su clave primaria
        Almacen almacen = session.get(Almacen.class, id);

        // Cerramos sesión
        session.close();

        return almacen;
    }
}
