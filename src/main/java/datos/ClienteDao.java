package datos;

import java.util.List;

import entidades.Cliente;

public interface ClienteDao {
	boolean agregarCliente(Cliente c);
    List<Cliente> listarClientes();
	
}
