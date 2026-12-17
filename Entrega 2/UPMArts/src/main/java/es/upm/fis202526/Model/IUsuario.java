package es.upm.fis202526.Model;

public interface IUsuario {
	String getNombreUsuario();
	void setNombreUsuario(String nombreUsuario);
	String getNombreCompleto();
	void setNombreCompleto(String nombreCompleto);
	String getEmail();
	String getContrasennia();
	void setContrasennia(String contrasennia);
	boolean verificarContrasennia(String contrasennia);
	void destroy();
}
