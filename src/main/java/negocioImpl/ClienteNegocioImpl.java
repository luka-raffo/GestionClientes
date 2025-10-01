package negocioImpl;

import java.util.List;

import datosImpl.ClienteDaoImpl;
import entidades.Cliente;
import negocio.ClienteNegocio;

public class ClienteNegocioImpl implements ClienteNegocio {

	private ClienteDaoImpl clienteDao = new ClienteDaoImpl();

    @Override
    public boolean agregarCliente(Cliente c) {
        // aquí se pueden agregar validaciones extra antes de guardar
        return clienteDao.agregarCliente(c);
    }

    @Override
    public List<Cliente> listarClientes() {
        return clienteDao.listarClientes();
    }

}
