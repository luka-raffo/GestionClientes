package datosImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import datos.UsuarioDao;
import entidades.Usuario;

public class UsuarioDaoImpl implements UsuarioDao {

	@Override
	public Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3307/sistema_clientes", "root", "root"
        );
    }

	@Override
	public Usuario validarUsuario(String user, String pass) {
        Usuario u = null;
        String sql = "SELECT * FROM usuarios WHERE usuario=? AND contrasena=?";
        try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        
        try (Connection cn = obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, user);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                u = new Usuario();
                u.setIdUsuario(rs.getInt("id_usuario"));
                u.setUsuario(rs.getString("usuario"));
                u.setContrasena(rs.getString("contrasena"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return u;
    }

}
