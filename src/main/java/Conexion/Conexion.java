/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author erickrosalesdelamora
 */
public class Conexion {
    public static Connection getConexion(){
        
        Connection objConexion = null;  // Hacemos un objeto de tipo Connection, sin inicializar
        
        String baseDatos = "punto_software";
        String url = "jdbc:mysql://localhost:3306/"+ baseDatos;
        String usuario = "root";
        String password = "admin123";
        
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");  // En memoria, se carga la clase de conexion a la BD
            objConexion = DriverManager.getConnection(url, usuario, password);  // Usamos una clase y su metodo (le mandamos argumentos), de la clase de conexion que cargamos, e inicializamos al objeto
        }catch (Exception e){
            System.out.println("Se produjo error al intentar conectarse a la BD: " +e.getMessage());
        }
        return objConexion;
    }
    
    
    
    
    
    
    
    public static void main(String[] args) {
        var objConexxion = Conexion.getConexion();
        if (objConexxion != null) {
            System.out.println("Conexion exitosa");
        }else{
            System.out.println("Conexion fallida");
        }
    }
    
}
