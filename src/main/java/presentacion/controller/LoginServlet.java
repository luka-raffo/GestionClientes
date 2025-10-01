package presentacion.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import entidades.Usuario;
import negocioImpl.ClienteNegocioImpl;
import negocioImpl.UsuarioNegocioImpl;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private ClienteNegocioImpl clienteNegocio = new ClienteNegocioImpl();
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 request.setAttribute("listaClientes", clienteNegocio.listarClientes());
	        request.getRequestDispatcher("clientes.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 String usuario = request.getParameter("usuario");
	     String contrasena = request.getParameter("password");
	     
	     UsuarioNegocioImpl usuarioNegocio = new UsuarioNegocioImpl();
		
	     Usuario u = usuarioNegocio.login(usuario,contrasena);
	     
	     if (u != null) {
	            HttpSession session = request.getSession();
	            session.setAttribute("usuarioLogueado", u.getUsuario());
	            response.sendRedirect("ClienteServlet");  
	        } else {
	            request.setAttribute("error", "Usuario o contraseña incorrectos.");
	            request.getRequestDispatcher("Login.jsp").forward(request, response);
	        }
	}

}
