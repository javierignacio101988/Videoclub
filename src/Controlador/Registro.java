/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Vista.Listar;
import bd.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author javier
 */
public class Registro extends Listar{
    public static boolean agregarPelicula(String codigo,String titulo,String formato ,int duracion,String categoria,String director,boolean estreno) {
        try{
            Connection conectar = Conexion.getConnection();
            String query="INSERT INTO pelicula(codigo,titulo,formato,duracion,categoria,director,estreno)VALUE(?,?,?,?,?,?,?)";
            PreparedStatement insertar = conectar.prepareStatement(query);
            insertar.setString(1,codigo);
            insertar.setString(2,titulo);
            insertar.setString(3,formato);
            insertar.setInt(4,duracion);
            insertar.setString(5,categoria);
            insertar.setString(6,director);
            insertar.setBoolean(7,estreno);
            insertar.execute();
            insertar.close();
            conectar.close();
            JOptionPane.showMessageDialog(null, "Pelicula agregada correctamente.");
            return true;
        
        }
        catch(Exception b){
            JOptionPane.showMessageDialog(null, "No puede repetir el mismo Código.");
            return false;
        
        }
       
    
    }
     public static void eliminarPelicula(){
        
        DefaultTableModel modelo = new DefaultTableModel();
        PreparedStatement ps = null;
        int selFila ;
        
        try {
            
            selFila =jTable.getSelectedRow();
            if (selFila ==-1){
                JOptionPane.showMessageDialog(null, "Debe seleccionar una película", "Validación", JOptionPane.WARNING_MESSAGE);
            }
            else{
                Conexion objCon = new Conexion();
                Connection conn =objCon.getConnection();
                int Fila = jTable.getSelectedRow();
                String codigo =jTable.getValueAt(Fila, 0).toString();
                ps = conn.prepareStatement("DELETE FROM pelicula WHERE codigo=?");
                ps.setString(1,codigo);
                ps.execute();
                JOptionPane.showMessageDialog(null, "Película eliminada correctamente");
                modelo.removeRow(Fila);
            }  
        }catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Debe seleccionar una fila", "Validación", JOptionPane.WARNING_MESSAGE);

        }
     }
     
     public static void buscarPelicula(){
        String campo = jBuscar.getText();
        String where = "";
        if(!"".equals(campo)){
            where = "WHERE codigo ='"+ campo +"'";  
        }
        try {
            DefaultTableModel modelo = new DefaultTableModel();
            jTable.setModel(modelo);
            PreparedStatement ps = null;
            ResultSet rs = null;
            Conexion conn = new Conexion();
            Connection con = conn.getConnection();
            
            String sql ="SELECT codigo,titulo,formato,duracion,categoria,director,estreno FROM pelicula "
                    + where;
            System.out.println(sql);
            ps=con.prepareStatement(sql);
            rs=ps.executeQuery();
            ResultSetMetaData rsMd =rs. getMetaData();
            int cantidadColumnas = rsMd.getColumnCount();
            modelo.addColumn("Código");
            modelo.addColumn("Titulo");
            modelo.addColumn("Formato");
            modelo.addColumn("Duración");
            modelo.addColumn("Categoria");
            modelo.addColumn("Director");
            modelo.addColumn("Estreno");
            while(rs.next()){
                Object[]filas =new Object[cantidadColumnas];
                for (int i = 0; i<cantidadColumnas ; i++){
                    filas[i]=rs.getObject(i+1);
                }
                modelo.addRow(filas);
            }  
        } catch (Exception ex) {
            System.err.println(ex.toString());
        }
    }
}
