/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/*
 Importamos las anotaciones de persistencia
 que permiten a Hibernate mapear la clase
 con la tabla de la base de datos.
*/
import javax.persistence.*;

/*
 @Entity indica que esta clase es una
 entidad persistente manejada por Hibernate.
*/
@Entity

/*
 @Table indica el nombre de la tabla
 en la base de datos.
*/
@Table(name = "almacen")

/**
 *
 * @author BRAND
 */
public class Almacen {

    /*
     @Id indica que este atributo es
     la clave primaria de la tabla.
    */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    /* Sincronización con el esquema físico: 
      Cambiamos "idAlmacen" por "id_almacen"
    */
    @Column(name = "id_almacen") 
    private int idAlmacen;

    /*
     Columna nombre de la tabla almacen
    */
    @Column(name = "nombre")
    private String nombre;

    /*
     Columna descripcion de la tabla almacen
    */
    @Column(name = "descripcion")
    private String descripcion;

    /*
     Constructor vacío obligatorio para Hibernate.
     Hibernate necesita crear objetos automáticamente.
    */
    public Almacen() {
    }

    /*
     Constructor con parámetros
     útil para crear objetos manualmente.
    */
    public Almacen(int idAlmacen, String nombre, String descripcion) {
        this.idAlmacen = idAlmacen;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    /*
     Métodos GET y SET
     Hibernate utiliza estos métodos
     para acceder a los atributos.
    */

    public int getIdAlmacen() {
        return idAlmacen;
    }

    public void setIdAlmacen(int idAlmacen) {
        this.idAlmacen = idAlmacen;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}