package negocioImpl;

import datos.UsuarioDao;
import datosImpl.UsuarioDaoImpl;
import entidades.Usuario;
import negocio.UsuarioNegocio;

public class UsuarioNegocioImpl implements UsuarioNegocio {

	private UsuarioDaoImpl usuarioDao;

    public UsuarioNegocioImpl() {
        this.usuarioDao = new UsuarioDaoImpl();
    }
	
	
	@Override
	public Usuario login(String usuario, String contrasena) {
		return usuarioDao.validarUsuario(usuario, contrasena);
	}

}
