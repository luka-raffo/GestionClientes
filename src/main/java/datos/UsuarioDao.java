package datos;

import java.sql.Connection;
import java.sql.SQLException;

import entidades.Usuario;

public interface UsuarioDao {

	public Connection obtenerConexion() throws SQLException;
	public Usuario validarUsuario(String user, String pass);
	
}
