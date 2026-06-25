/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bd;


import java.sql.DriverManager;

/**
 *
 * @author javier
 */
public class Conexion {

    public static java.sql.Connection getConnection() {
        java.sql.Connection connection = null;

        try {
            System.out.println("CONECTADO CORRECTAMENTE A LA BD");       
            String driverClassName = "com.mysql.jdbc.Driver";
            String driverUr1 = "jdbc:mysql://localhost/videoclub";
            Class.forName(driverClassName);
            connection = DriverManager.getConnection(driverUr1, "root", "");
            
        } catch (Exception a) {

            a.printStackTrace();

        }
        return connection;

    }

}
