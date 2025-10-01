<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="entidades.Cliente" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Listado de Clientes</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- DataTables -->
    <link rel="stylesheet" href="https://cdn.datatables.net/1.13.6/css/dataTables.bootstrap5.min.css"/>
    <script src="https://code.jquery.com/jquery-3.7.0.min.js"></script>
    <script src="https://cdn.datatables.net/1.13.6/js/jquery.dataTables.min.js"></script>
    <script src="https://cdn.datatables.net/1.13.6/js/dataTables.bootstrap5.min.js"></script>

    <script>
    $(document).ready(function() {
        $('#tablaClientes').DataTable({
            language: {
                url: "//cdn.datatables.net/plug-ins/1.13.6/i18n/es-ES.json"
            },
            pageLength: 5
        });
    });
    </script>
</head>
<body class="bg-light">

<div class="container mt-5">
    <!-- Usuario logueado -->
    <div class="alert alert-primary d-flex justify-content-between align-items-center">
        <span>Bienvenido, <strong><%= session.getAttribute("usuarioLogueado") %></strong></span>
        <a href="clientes.jsp" class="btn btn-sm btn-outline-secondary">➕ Nuevo Cliente</a>
    </div>

    <div class="card shadow">
        <div class="card-header bg-primary text-white">
            Listado de Clientes
        </div>
        <div class="card-body">
            <table id="tablaClientes" class="table table-striped">
                <thead>
                    <tr>
                        <th>DNI</th>
                        <th>CUIL</th>
                        <th>Nombre</th>
                        <th>Apellido</th>
                        <th>Sexo</th>
                        <th>Fecha Nac.</th>
                        <th>Dirección</th>
                        <th>Nacionalidad</th>
                        <th>Localidad</th>
                        <th>Provincia</th>
                        <th>Correo</th>
                        <th>Teléfono</th>
                    </tr>
                </thead>
                <tbody>
                <%
                    List<Cliente> lista = (List<Cliente>) request.getAttribute("listaClientes");
                    if (lista != null) {
                        for (Cliente cli : lista) {
                %>
                    <tr>
                        <td><%= cli.getDni() %></td>
                        <td><%= cli.getCuil() %></td>
                        <td><%= cli.getNombre() %></td>
                        <td><%= cli.getApellido() %></td>
                        <td><%= cli.getSexo() %></td>
                        <td><%= cli.getFechaNacimiento() %></td>
                        <td><%= cli.getDireccion() %></td>
                        <td><%= cli.getNacionalidad() %></td>
                        <td><%= cli.getLocalidad() %></td>
                        <td><%= cli.getProvincia() %></td>
                        <td><%= cli.getCorreoElectronico() %></td>
                        <td><%= cli.getTelefono() %></td>
                    </tr>
                <%
                        }
                    }
                %>
                </tbody>
            </table>
        </div>
    </div>
</div>

</body>
</html>
