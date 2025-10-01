package datosImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import datos.ClienteDao;
import entidades.Cliente;

public class ClienteDaoImpl implements ClienteDao {

	private String url = "jdbc:mysql://localhost:3307/sistema_clientes";
    private String user = "root";
    private String pass = "root";

    private Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }

    @Override
    public boolean agregarCliente(Cliente c) {
        String sql = "INSERT INTO clientes (dni, cuil, nombre, apellido, sexo, fecha_nacimiento, direccion, nacionalidad, localidad, provincia, correo_electronico, telefono) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection cn = obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, c.getDni());
            ps.setString(2, c.getCuil());
            ps.setString(3, c.getNombre());
            ps.setString(4, c.getApellido());
            ps.setString(5, c.getSexo());
            ps.setString(6, c.getFechaNacimiento());
            ps.setString(7, c.getDireccion());
            ps.setString(8, c.getNacionalidad());
            ps.setString(9, c.getLocalidad());
            ps.setString(10, c.getProvincia());
            ps.setString(11, c.getCorreoElectronico());
            ps.setString(12, c.getTelefono());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Cliente> listarClientes() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes";
        try (Connection cn = obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente c = new Cliente();
                c.setIdCliente(rs.getInt("id_cliente"));
                c.setDni(rs.getString("dni"));
                c.setCuil(rs.getString("cuil"));
                c.setNombre(rs.getString("nombre"));
                c.setApellido(rs.getString("apellido"));
                c.setSexo(rs.getString("sexo"));
                c.setFechaNacimiento(rs.getString("fecha_nacimiento"));
                c.setDireccion(rs.getString("direccion"));
                c.setNacionalidad(rs.getString("nacionalidad"));
                c.setLocalidad(rs.getString("localidad"));
                c.setProvincia(rs.getString("provincia"));
                c.setCorreoElectronico(rs.getString("correo_electronico"));
                c.setTelefono(rs.getString("telefono"));
                lista.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
	
	
}
