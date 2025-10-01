package entidades;

public class Cliente {

	 private int idCliente;
	    private String dni;
	    private String cuil;
	    private String nombre;
	    private String apellido;
	    private String sexo;
	    private String fechaNacimiento;
	    private String direccion;
	    private String nacionalidad;
	    private String localidad;
	    private String provincia;
	    private String correoElectronico;
	    private String telefono;

	    // Getters & Setters
	    public int getIdCliente() { return idCliente; }
	    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

	    public String getDni() { return dni; }
	    public void setDni(String dni) { this.dni = dni; }

	    public String getCuil() { return cuil; }
	    public void setCuil(String cuil) { this.cuil = cuil; }

	    public String getNombre() { return nombre; }
	    public void setNombre(String nombre) { this.nombre = nombre; }

	    public String getApellido() { return apellido; }
	    public void setApellido(String apellido) { this.apellido = apellido; }

	    public String getSexo() { return sexo; }
	    public void setSexo(String sexo) { this.sexo = sexo; }

	    public String getFechaNacimiento() { return fechaNacimiento; }
	    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

	    public String getDireccion() { return direccion; }
	    public void setDireccion(String direccion) { this.direccion = direccion; }

	    public String getNacionalidad() { return nacionalidad; }
	    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }

	    public String getLocalidad() { return localidad; }
	    public void setLocalidad(String localidad) { this.localidad = localidad; }

	    public String getProvincia() { return provincia; }
	    public void setProvincia(String provincia) { this.provincia = provincia; }

	    public String getCorreoElectronico() { return correoElectronico; }
	    public void setCorreoElectronico(String correoElectronico) { this.correoElectronico = correoElectronico; }

	    public String getTelefono() { return telefono; }
	    public void setTelefono(String telefono) { this.telefono = telefono; }
	
}
