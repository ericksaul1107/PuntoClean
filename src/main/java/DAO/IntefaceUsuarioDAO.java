/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

import Model.Usuario;
import java.util.List;

/**
 *
 * @author erickrosalesdelamora
 */
public interface IntefaceUsuarioDAO {
    List<Usuario> listaUsuario();
    boolean buscarUsuarioId(Usuario usuario);
    boolean agregarUsuario(Usuario usuario);
    boolean modificarUsuario(Usuario usuario);
    boolean eliminarUsuario(Usuario usuario);
}
