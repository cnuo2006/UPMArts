package es.upm.fis202526.Controller;


import es.upm.fis202526.Model.*;
import es.upm.fis202526.Persistence.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class ListaUsuarios {
	private static ListaUsuarios instance;
	private HashMap<String, IUsuario> usuarios;
	private IBDUsuario persistencia;
	private Set<String> nickProhibidos;

	private ListaUsuarios() {
		this.usuarios = new HashMap<>();
		this.persistencia = BDUsuario.getInstance();
		this.nickProhibidos = cargarNickProhibidos();
	}

	public static ListaUsuarios getInstance() {
		if (instance == null) {
			instance =  new ListaUsuarios();
		}
		return instance;
	}
	public int getNumUsuarios() {
		return usuarios.size();
	}
	
	public void darDeAltaUsuario(IUsuario usuario) {
		validarUsuario(usuario);
		if (persistencia.seleccionar(usuario.getEmail()) != null) {
			throw new IllegalArgumentException("El email ya está registrado");
		}
		persistencia.insertar(usuario);
		usuarios.put(usuario.getEmail(), usuario);
	}
	
	public IUsuario consultarUsuario(String email) {
		if (usuarios.containsKey(email)) {
			return usuarios.get(email);
		}
		IUsuario usuario = persistencia.seleccionar(email);
		if (usuario != null) {
			usuarios.put(email, usuario);
		}
		return usuario;
	}
	
	public void actualizarUsuario(IUsuario usuario) {
		persistencia.actualizar(usuario);
		usuarios.put(usuario.getEmail(), usuario);
	}
	
	public void darDeBajaUsuario(String email) {
		persistencia.borrar(email);
		usuarios.remove(email);
	}

	public Set<String> cargarNickProhibidos() {
		Set<String> prohibidos = new HashSet<>();
		File archivo = new File("list_raw");
		if (!archivo.exists()) {
			return prohibidos;
		}
		try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
			String linea;
			while ((linea = br.readLine()) != null) {
				String nick = linea.trim().toLowerCase();
				if (!nick.isEmpty()) {
					prohibidos.add(nick);
				}
			}
		} catch (IOException e) {
			System.out.println("Error al cargar lista de nicks prohibidos: " + e.getMessage());
		}
		return prohibidos;
	}

	public boolean isNickProhibido(String nick) {
		return nickProhibidos.contains(nick.toLowerCase());
	}

	private void validarUsuario(IUsuario u) {
		String nick = u.getNombreUsuario();
		if (!nick.matches("^[a-zA-Z0-9]{4,12}$"))
			throw new IllegalArgumentException("El nombre de usuario debe tener entre 4 y 12 caracteres alfanuméricos");
		if (nickProhibidos.contains(nick.toLowerCase()))
			throw new IllegalArgumentException("El nombre de usuario no está permitido");
	}
}
