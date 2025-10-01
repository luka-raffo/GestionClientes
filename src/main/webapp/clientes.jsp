<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="entidades.Cliente" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Pantalla de Clientes</title>

    <!-- Bootstrap 5 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- DataTables + Bootstrap -->
    <link rel="stylesheet" href="https://cdn.datatables.net/1.13.6/css/dataTables.bootstrap5.min.css"/>

    <script src="https://code.jquery.com/jquery-3.7.0.min.js"></script>
    <script src="https://cdn.datatables.net/1.13.6/js/jquery.dataTables.min.js"></script>
    <script src="https://cdn.datatables.net/1.13.6/js/dataTables.bootstrap5.min.js"></script>

    <script>
    $(document).ready(function() {
        $('#tablaClientes').DataTable({
            language: {
                url: "//cdn.datatables.net/plug-ins/1.13.6/i18n/es-ES.json"
            }
        });
    });
    </script>
</head>
<body class="bg-light">

<div class="container mt-5">
    <!-- Usuario logueado -->
    <div class="alert alert-primary d-flex justify-content-between align-items-center">
        <span>Bienvenido, <strong><%= session.getAttribute("usuarioLogueado") %></strong></span>
        
    </div>

    <!-- Formulario Alta Cliente -->
    <div class="card mb-4 shadow">
        <div class="card-header bg-success text-white">
            Alta de Cliente
        </div>
        <div class="card-body">
            <form action="ClienteServlet" method="post" class="row g-3">
    <div class="col-md-4">
        <label class="form-label">DNI</label>
        <input type="number" name="dni" class="form-control"
               min="100000" max="99999999"
               title="El DNI debe tener entre 6 y 8 dígitos"
               required>
    </div>

    <div class="col-md-4">
        <label class="form-label">CUIL</label>
        <input type="text" name="cuil" class="form-control"
       pattern="[0-9]{11}" 
       maxlength="11"
       minlength="11"
       title="El CUIL debe tener exactamente 11 dígitos numéricos"
       required>

    </div>

    <div class="col-md-4">
        <label class="form-label">Teléfono</label>
        <input type="tel" name="telefono" class="form-control"
               pattern="[0-9]{10}"
               title="El teléfono debe tener 10 dígitos"
               required>
    </div>

    <div class="col-md-6">
        <label class="form-label">Nombre</label>
        <input type="text" name="nombre" class="form-control"
               pattern="[A-Za-zÁÉÍÓÚáéíóúÑñ ]+"
               title="Solo letras"
               required>
    </div>

    <div class="col-md-6">
        <label class="form-label">Apellido</label>
        <input type="text" name="apellido" class="form-control"
               pattern="[A-Za-zÁÉÍÓÚáéíóúÑñ ]+"
               title="Solo letras"
               required>
    </div>

    <div class="col-md-4">
        <label class="form-label">Sexo</label>
        <select name="sexo" class="form-select" required>
            <option value="M">M</option>
            <option value="F">F</option>
            <option value="Otro">Otro</option>
        </select>
    </div>

    <div class="col-md-4">
        <label class="form-label">Fecha de nacimiento</label>
        <input type="date" name="fechaNacimiento" class="form-control"
               max="<%= java.time.LocalDate.now() %>"
               title="La fecha no puede ser futura"
               required>
    </div>

    <div class="col-md-4">
        <label class="form-label">Correo electrónico</label>
        <input type="email" name="correoElectronico" class="form-control"
               title="Debe ser un correo válido"
               required>
    </div>

    <div class="col-md-6">
        <label class="form-label">Dirección</label>
        <input type="text" name="direccion" class="form-control"
               title="Puede contener letras y números"
               required>
    </div>

    <div class="col-md-6">
        <label class="form-label">Nacionalidad</label>
        <input type="text" name="nacionalidad" class="form-control"
               pattern="[A-Za-zÁÉÍÓÚáéíóúÑñ ]+"
               title="Solo letras"
               required>
    </div>

    <div class="col-md-6">
        <label class="form-label">Localidad</label>
        <input type="text" name="localidad" class="form-control"
               pattern="[A-Za-zÁÉÍÓÚáéíóúÑñ ]+"
               title="Solo letras"
               required>
    </div>

    <div class="col-md-6">
        <label class="form-label">Provincia</label>
        <input type="text" name="provincia" class="form-control"
               pattern="[A-Za-zÁÉÍÓÚáéíóúÑñ ]+"
               title="Solo letras"
               required>
    </div>

    <div class="col-12">
        <button type="submit" class="btn btn-success">Guardar Cliente</button>
    </div>
</form>
        </div>
    </div>
    

<!-- Botón para ir al listado -->
<div class="text-center mb-4">
    <a href="ClienteServlet?accion=listar" class="btn btn-primary">
        📋 Ver Listado de Clientes
    </a>
</div>

    <!-- Mensaje de error -->
<%
    String error = (String) request.getAttribute("error");
    if (error != null) {
%>
    <div class="alert alert-danger"><%= error %></div>
<% } %>

<%
    String mensaje = (String) request.getAttribute("mensaje");
    if (mensaje != null) {
%>
    <div class="alert alert-success"><%= mensaje %></div>
<% } %>

   

</body>
</html>
