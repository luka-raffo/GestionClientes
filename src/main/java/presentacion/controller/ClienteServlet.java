package presentacion.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import entidades.Cliente;
import negocioImpl.ClienteNegocioImpl;

@WebServlet("/ClienteServlet")
public class ClienteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ClienteNegocioImpl clienteNegocio = new ClienteNegocioImpl();

    public ClienteServlet() {
        super();
    }
    
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");

        if ("listar".equals(accion)) {
            request.setAttribute("listaClientes", clienteNegocio.listarClientes());
            request.getRequestDispatcher("listadoClientes.jsp").forward(request, response);
        } else {
            // Si no hay acción, mostrar alta por defecto
            request.getRequestDispatcher("clientes.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        Cliente c = new Cliente();
        c.setDni(request.getParameter("dni"));
        c.setCuil(request.getParameter("cuil"));
        c.setNombre(request.getParameter("nombre"));
        c.setApellido(request.getParameter("apellido"));
        c.setSexo(request.getParameter("sexo"));
        c.setFechaNacimiento(request.getParameter("fechaNacimiento"));
        c.setDireccion(request.getParameter("direccion"));
        c.setNacionalidad(request.getParameter("nacionalidad"));
        c.setLocalidad(request.getParameter("localidad"));
        c.setProvincia(request.getParameter("provincia"));
        c.setCorreoElectronico(request.getParameter("correoElectronico"));
        c.setTelefono(request.getParameter("telefono"));

        boolean exito = clienteNegocio.agregarCliente(c);

        if (exito) {
            request.setAttribute("mensaje", "Cliente agregado correctamente ✅");
        } else {
            request.setAttribute("error", "Debe ingresar todos los campos correctamente o el cliente ya existe ❌");
        }

        request.getRequestDispatcher("clientes.jsp").forward(request, response);
    }
}
