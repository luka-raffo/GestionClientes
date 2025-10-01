package negocio;

import java.util.List;

import entidades.Cliente;

public interface ClienteNegocio {

	boolean agregarCliente(Cliente c);
    List<Cliente> listarClientes();
	
}
