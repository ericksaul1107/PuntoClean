/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author erickrosalesdelamora
 */
public class UsuarioDAO implements IntefaceUsuarioDAO{

    @Override
    public List<Usuario> listaUsuario() {
        
         List<Usuario> usuarios = new ArrayList<>();
         
         PreparedStatement ps;  // Objeto que nos ayuda a preparar y ejecutar la consulta sql
         ResultSet rs;          // objeto que nos ayuda a recibir  la consulta sql
         Connection con = Conexion.Conexion.getConexion();  // Objeto con la conexion a la bd
         String consultaSql = "SELECT * FROM Usuario ORDER BY id";
         
         try {
            ps = con.prepareStatement(consultaSql); // Con nuestra conexion y su metodo (con la consulta), traemos un objeto tipo prepareStatement(sql) ya con la consulta
            rs = ps.executeQuery();         // Ejecutamos la consulta con nuestro metodo executeQuery() y la recibimos con ResulSet
            while(rs.next()){   // .next devuelve false si no hay nada, o si hay, se coloca en primer posicion
                Usuario usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("idUsuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setPermiso(rs.getString("perimiso"));
                usuarios.add(usuario);
            }
        } catch (Exception e) {
             System.out.println("Error al listar usuarios: "+e.getMessage());
        }
         finally{
             try {
                 con.close();
             } catch (Exception e) {
                 System.out.println("Error al cerrar conexion: "+e.getMessage());
             }
         }
         return usuarios;
    }

    @Override
    public boolean buscarUsuarioId(Usuario usuario) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean agregarUsuario(Usuario usuario) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean modificarUsuario(Usuario usuario) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean eliminarUsuario(Usuario usuario) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
    
}
