package es.upm.fis202526.Model;

import es.upm.fis202526.Controller.ListaUsuarios;
import es.upm.fis202526.Util.PasswordUtil;

import java.util.Objects;

public abstract class Usuario implements IUsuario {
	protected String nombreUsuario;
	protected String nombreCompleto;
	protected final String email;
	protected String contrasennia;

	public Usuario(String nombreUsuario, String nombreCompleto, String email, String contrasennia) {
		this.nombreUsuario = nombreUsuario;
		this.nombreCompleto = nombreCompleto;
		this.email = email;
		setContrasennia(contrasennia);
	}

	@Override
	public String getNombreUsuario() {
		return nombreUsuario;
	}

	@Override
	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	@Override
	public String getNombreCompleto() {
		return nombreCompleto;
	}

	@Override
	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}

	@Override
	public String getEmail() {
		return email;
	}

	@Override
	public String getContrasennia() {
		return contrasennia;
	}

	@Override
	public void setContrasennia(String plano) {
		this.contrasennia = PasswordUtil.hashContrasennia(plano);
	}

	@Override
	public boolean verificarContrasennia(String plano) {
		return PasswordUtil.verificarContrasennia(plano, this.contrasennia);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (!(obj instanceof Usuario)) return false;
		Usuario usuario = (Usuario) obj;
		return Objects.equals(email, usuario.email);
	}

	@Override
	public int hashCode() {
		return Objects.hash(email);
	}

	@Override
	public void destroy() {
		ListaUsuarios.getInstance().darDeBajaUsuario(this.email);
	}
}
