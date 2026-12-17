package es.upm.fis202526.Model;

public class Administrador extends Usuario {
	private String telefono;

	public Administrador(String nombreUsuario, String nombreCompleto, String email, String contrasennia, String telefono){
		super(nombreUsuario, nombreCompleto, email, contrasennia);
		this.telefono = telefono;
	}
	
	public String getTelefono() {
		return telefono;
	}
	
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
}
