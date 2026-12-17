package es.upm.fis202526.GUI;


import es.upm.fis202526.Controller.ListaUsuarios;
import es.upm.fis202526.Factory.UsuarioManagerFactory;
import es.upm.fis202526.Model.*;
import servidor.*;

import java.util.Scanner;

public class VistaUsuario {
	private Scanner scanner;
	private ListaUsuarios controller;
	private UsuarioManagerFactory factory;
	private IUsuario currentUser;
	private VistaPreferenciaArtistica vistaPreferencias;

	public VistaUsuario() {
		this.scanner = new Scanner(System.in);
		this.controller = ListaUsuarios.getInstance();
		this.factory = UsuarioManagerFactory.getInstance();
		this.vistaPreferencias = new VistaPreferenciaArtistica();
	}

	public void mostrarMenuPrincipal() {
		System.out.println("Bienvenido a UPM Arts");
		while (true) {
			System.out.println("\n=== UPM Arts ===");
			System.out.println("1. Iniciar sesión");
			System.out.println("2. Registrarse como participante");
			System.out.println("3. Salir");
			System.out.print("\ntUPM> ");
			int op = leerInt();
			switch (op) {
				case 1: iniciarSesion(); break;
				case 2: altaParticipante(); break;
				case 3: return;
				default: System.out.println("Opción no válida");
			}
		}
	}

	public void iniciarSesion() {
		String email = introducirEmail();
		String pass = introducirContrasennia();

		Usuario u = null;
		try {
			u = (Usuario) controller.consultarUsuario(email);
		} catch (RuntimeException e) {
			System.out.println("Error al consultar la base de datos: " + e.getMessage());
			return;
		}
		if (u != null && u.verificarContrasennia(pass)) {
			currentUser = u;
			System.out.println("Bienvenido " + u.getNombreCompleto());
			menuPrincipalLogueado();
		} else {
			System.out.println("Credenciales incorrectas.");
		}
	}

	private void menuPrincipalLogueado() {
		while (true) {
			System.out.println("\n--- Menú de usuario ---");
			System.out.println("0. Darme de baja (eliminar mi cuenta)");
			System.out.println("1. Ver mi perfil");
			System.out.println("2. Editar mi perfil");
			System.out.println("3. Gestionar preferencias artísticas");
			System.out.println("4. Cerrar sesión");
			if (esAdministrador()) {
				System.out.println("5. Dar de alta instructor");
				System.out.println("6. Dar de baja instructor");
				System.out.println("7. Dar de baja participante");
				System.out.println("8. Representar instructor");
				System.out.println("9. Representar participante");
			}
			System.out.print("\ntUPM> ");
			int op = leerInt();
			switch (op) {
				case 0: bajaPropia(); break;
				case 1: mostrarPerfil(); break;
				case 2: editarParticipante(); break;
				case 3: gestionarPreferencias(); break;
				case 4: cerrarSesion(); return;
				case 5: if (esAdministrador()) altaInstructor(); else System.out.println("No tienes esta opción"); break;
				case 6: if (esAdministrador()) bajaInstructor(); else System.out.println("No tienes esta opción"); break;
				case 7: if (esAdministrador()) bajaParticipante(); else System.out.println("No tienes esta opción");  break;
				case 8: if (esAdministrador()) representarInstructor(); else System.out.println("No tienes esta opción"); break;
				case 9: if (esAdministrador()) representarParticipante(); else System.out.println("No tienes esta opción"); break;
				default: System.out.println("Opción inválida.");
			}
		}
	}
	
	public void cerrarSesion() {
		currentUser = null;
		System.out.println("Sesión cerrada.");
	}

	private void bajaPropia() {
		if (currentUser == null) {
			System.out.println("No hay sesión iniciada.");
			return;
		}
		if (currentUser instanceof Administrador) {
			System.out.println("Los administradores no pueden darse de baja voluntariamente.");
			return;
		}
		System.out.print("¿Está seguro de que desea eliminar su cuenta? Esta acción es irreversible (s/n): ");
		String conf = scanner.nextLine();
		if (conf.equalsIgnoreCase("s")) {
			try {
				currentUser.destroy();
				currentUser = null;
				System.out.println("Su cuenta ha sido eliminada. Sesión cerrada.");
			} catch (RuntimeException e) {
				System.out.println("Error al eliminar la cuenta: " + e.getMessage());
			}
		} else {
			System.out.println("Operación cancelada.");
		}
	}
	
	public void altaParticipante() {
		System.out.println("\n--- Alta participante ---");
		// Limpiamos los espacios en blanco y convertimos a minúsculas inmediatamente
		String email = introducirEmail().trim().toLowerCase();
		String nick = introducirNombre().trim();
		String nombreCompleto = introducirNombreCompleto().trim();
		String contrasennia = introducirContrasennia();
		String dni = introducirDNI().trim();
		String tarjeta = introducirNumTarjeta().trim();

		// Validaciones de formato previas
		if (!nick.matches("^[a-zA-Z0-9]{4,12}$") || controller.isNickProhibido(nick) || nick.equalsIgnoreCase("admin")) {
			System.out.println("Error: Nick inválido o prohibido.");
			return;
		}
		if (!email.matches("^[a-z0-9+_.-]+@(.+)$")) {
			System.out.println("Error: Formato de email inválido.");
			return;
		}
		if (!contrasennia.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{12,}$")) {
			System.out.println("Error: La contraseña no cumple los requisitos mínimos de seguridad.");
			return;
		}
		if (!dni.matches("\\d{8}[A-Za-z]")) {
			System.out.println("Error: DNI inválido.");
			return;
		}
		if (!tarjeta.matches("\\d{16}")) {
			System.out.println("Error: Número de tarjeta inválido.");
			return;
		}

		// Clasificación infalible de dominios UPM
		boolean esUPM = email.endsWith("@upm.es") || email.endsWith("@alumnos.upm.es");

		IUsuario nuevo = null;

		if (esUPM) {
			System.out.println("Abriendo ventana de autenticación UPM...");
			IUPMUserData data = null;
			try {
				data = ExternalLDAP.LoginLDAP();
			} catch (RuntimeException e) {
				System.out.println("Error al abrir la ventana de autenticación UPM: " + e.getMessage());
				return;
			}
			if (data == null || !data.getEmail().trim().toLowerCase().equalsIgnoreCase(email)) {
				System.out.println("Autenticación cancelada, fallida, o el email no coincide con el introducido.");
				return;
			}

			UPMUsers rol = data.getRol();
			if (rol == UPMUsers.ALUMNO) {
				String matricula = introducirMatricula().trim();
				try {
					nuevo = factory.crearUsuario(false, "EstudianteUPM", nick, nombreCompleto, email, contrasennia, dni, tarjeta, matricula);
				} catch (RuntimeException e) {
					System.out.println("Error: " + e.getMessage());
					return;
				}
			} else if (rol == UPMUsers.PDI || rol == UPMUsers.PAS) {
				String fechaStr = introducirFechaAntiguedad().trim();
				try {
					nuevo = factory.crearUsuario(false, "PersonalUPM", nick, nombreCompleto, email, contrasennia, dni, tarjeta, fechaStr, rol.toString());
				} catch (RuntimeException e) {
					System.out.println("Error: " + e.getMessage());
					return;
				}
			} else {
				System.out.println("Rol UPM no reconocido.");
				return;
			}
		} else {
			try {
				nuevo = factory.crearUsuario(false, "ParticipanteExterno", nick, nombreCompleto, email, contrasennia, dni, tarjeta);
			} catch (RuntimeException e) {
				System.out.println("Error: " + e.getMessage());
				return;
			}
		}

		if (nuevo == null) return;

		try {
			controller.darDeAltaUsuario(nuevo);
			System.out.println("Participante registrado correctamente.");
			new Correo().enviarEmail(email, nick, contrasennia);
			if (nuevo instanceof IParticipanteExterno) {
				System.out.print("¿Desea añadir preferencias artísticas? (s/n): ");
				if (scanner.nextLine().equalsIgnoreCase("s")) {
					vistaPreferencias.crearPreferenciaArtistica((IParticipanteExterno) nuevo);
				}
			}
		} catch (RuntimeException e) {
			System.out.println("Error al registrar el participante: " + e.getMessage());
		}
	}
	
	public void bajaParticipante() {
		if (!esAdministrador()) {
			System.out.println("Acción restringida a administradores.");
			return;
		}
		String email = introducirEmail();
		IUsuario u = null;
		try {
			u = controller.consultarUsuario(email);
		} catch (RuntimeException e) {
			System.out.println("Error al consultar usuario: " + e.getMessage());
			return;
		}
		if (u == null) {
			System.out.println("Usuario no encontrado.");
			return;
		}
		if (u instanceof Administrador) {
			System.out.println("No se puede dar de baja a un administrador.");
			return;
		}
		if (!(u instanceof ParticipanteExterno) && !(u instanceof ParticipanteUPM)) {
			System.out.println("El usuario no es un participante.");
			return;
		}
		try {
			u.destroy();
			System.out.println("Participante eliminado.");
		} catch (Exception e) {
			System.out.println("Error al eliminar: " + e.getMessage());
			return;
		}
	}
	
	private void editarParticipante() {
		if (currentUser == null) {
			System.out.println("Debe iniciar sesión primero.");
			return;
		}
		if (!(currentUser instanceof IParticipanteExterno) && !(currentUser instanceof IParticipanteUPM)) {
			System.out.println("Solo los participantes pueden editar su perfil.");
			return;
		}
		System.out.println("Editando perfil de " + currentUser.getEmail());
		String nuevoNombre = introducirNuevoNombreCompleto();
		if (!nuevoNombre.trim().isEmpty()) {
			currentUser.setNombreCompleto(nuevoNombre);
		}
		String nuevaPass = introducirNuevaContrasennia();
		if (!nuevaPass.trim().isEmpty()) {
			if (nuevaPass.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{12,}$")) {
				currentUser.setContrasennia(nuevaPass);
			} else {
				System.out.println("Contraseña no cumple requisitos. No se cambió.");
			}
		}
		if (currentUser instanceof ParticipanteExterno) {
			String nuevaTarjeta = introducirNuevoNumTarjeta();
			if (!nuevaTarjeta.trim().isEmpty() && nuevaTarjeta.matches("\\d{16}")) {
				((ParticipanteExterno) currentUser).setNumTarjeta(nuevaTarjeta);
			}
		} else if (currentUser instanceof EstudianteUPM) {
			String matricula = introducirNuevaMatricula();
			if (!matricula.trim().isEmpty()) {
				((EstudianteUPM) currentUser).setNumMatricula(matricula);
			}
		}
		try {
			controller.actualizarUsuario(currentUser);
			System.out.println("Perfil actualizado.");
		} catch (RuntimeException e) {
			System.out.println("Error al actualizar el perfil: " + e.getMessage());
		}
	}
	
	private void altaInstructor() {
		if (!esAdministrador()) {
			System.out.println("Acción restringida a administradores.");
			return;
		}
		System.out.println("\n--- Alta instructor ---");
		String email = introducirEmail();
		String nick = introducirNombre();
		String nombreCompleto = introducirNombreCompleto();
		String contrasennia = introducirContrasennia();
		String dni = introducirDNI();
		String iban = introducirIBAN();

		try {
			IUsuario instructor = factory.crearUsuario(false, "Instructor", nick, nombreCompleto, email, contrasennia, dni, iban);
			controller.darDeAltaUsuario(instructor);
			System.out.println("Instructor registrado correctamente.");
			new Correo().enviarEmail(email, nick, contrasennia);
		} catch (RuntimeException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
	
	private void bajaInstructor() {
		if (!esAdministrador()) {
			System.out.println("Acción restringida a administradores.");
			return;
		}
		String email = introducirEmail();
		IUsuario u = null;
		try {
			u = controller.consultarUsuario(email);
		} catch (RuntimeException e) {
			System.out.println("Error al consultar usuario: " + e.getMessage());
			return;
		}
		if (u == null) {
			System.out.println("Usuario no encontrado.");
			return;
		}
		if (!(u instanceof Instructor)) {
			System.out.println("El usuario no es un instructor.");
			return;
		}
		try {
			u.destroy();
			System.out.println("Instructor eliminado.");
		} catch (Exception e) {
			System.out.println("Error al eliminar: " + e.getMessage());
		}
	}
	
	private void representarInstructor() {
		String email = introducirEmail();
		IUsuario u = null;
		try {
			u = controller.consultarUsuario(email);
		} catch (RuntimeException e) {
			System.out.println("Error al consultar: " + e.getMessage());
			return;
		}
		if (u == null || !(u instanceof Instructor)) {
			System.out.println("Instructor no encontrado.");
			return;
		}
		Instructor i = (Instructor) u;
		mostrarNombre(i);
		mostrarNombreCompleto(i);
		mostrarEmail(i);
		mostrarDNI(i);
		mostrarIBAN(i);
	}
	
	private void representarParticipante() {
		String email = introducirEmail();
		IUsuario u = null;
		try {
			u = controller.consultarUsuario(email);
		} catch (RuntimeException e) {
			System.out.println("Error al consultar: " + e.getMessage());
			return;
		}
		if (u == null || (!(u instanceof ParticipanteExterno) && !(u instanceof ParticipanteUPM))) {
			System.out.println("Participante no encontrado.");
			return;
		}
		mostrarNombre(u);
		mostrarNombreCompleto(u);
		mostrarEmail(u);
		mostrarDNI(u);
		if (u instanceof ParticipanteExterno) {
			mostrarNumTarjeta(u);
			System.out.println("Descuento: 0%");
		} else if (u instanceof EstudianteUPM) {
			EstudianteUPM e = (EstudianteUPM) u;
			mostrarMatricula(e);
			System.out.println("Descuento: " + (int)(e.calcularDescuento() * 100) + "%");
		} else if (u instanceof PersonalUPM) {
			PersonalUPM p = (PersonalUPM) u;
			mostrarFechaAntiguedad(p);
			System.out.println("Descuento: " + (int)(p.calcularDescuento() * 100) + "%");
		}
		// Mostrar preferencias artísticas si tiene
		if (u instanceof IParticipanteExterno) {
			System.out.println("Preferencias artísticas:");
			for (TDisciplina d : TDisciplina.values()) {
				PreferenciaArtistica pref = ((IParticipanteExterno) u).consultarPreferenciaArtistica(d);
				if (pref != null) {
					System.out.println("  - " + d.toString() + " (nivel " + pref.getNivel() + ")");
				}
			}
		}
	}

	private void mostrarPerfil() {
		// Muestra el perfil del usuario actual
		System.out.println("\n--- Mi perfil ---");
		mostrarNombre(currentUser);
		mostrarNombreCompleto(currentUser);
		mostrarEmail(currentUser);
		if (currentUser instanceof UsuarioConDNI)
			mostrarDNI(currentUser);
		if (currentUser instanceof IParticipanteExterno) {
			mostrarNumTarjeta(currentUser);
			System.out.println("Descuento: 0%");
			vistaPreferencias.representarPreferenciaArtistica((IParticipanteExterno) currentUser);
		}
		if (currentUser instanceof EstudianteUPM) {
			EstudianteUPM e = (EstudianteUPM) currentUser;
			mostrarNumTarjeta(currentUser);
			mostrarMatricula(currentUser);
			System.out.println("Descuento: " + (int)(e.calcularDescuento() * 100) + "%");
		}
		if (currentUser instanceof PersonalUPM) {
			PersonalUPM p = (PersonalUPM) currentUser;
			mostrarNumTarjeta(currentUser);
			mostrarFechaAntiguedad(currentUser);
			System.out.println("Descuento: " + (int)(p.calcularDescuento() * 100) + "%");
		}
		if (currentUser instanceof Instructor) {
			mostrarIBAN(currentUser);
		}
		if (currentUser instanceof Administrador) {
			mostrarTelefono(currentUser);
		}
	}

	private void gestionarPreferencias() {
		if (!(currentUser instanceof IParticipanteExterno)) return;
		IParticipanteExterno p = (IParticipanteExterno) currentUser;
		while (true) {
			System.out.println("\n--- Gestión preferencias ---");
			System.out.println("1. Añadir");
			System.out.println("2. Eliminar");
			System.out.println("3. Editar nivel");
			System.out.println("4. Volver");
			int op = leerInt();
			switch (op) {
				case 1: vistaPreferencias.crearPreferenciaArtistica(p); break;
				case 2: vistaPreferencias.eliminarPreferenciaArtistica(p); break;
				case 3: vistaPreferencias.editarPreferenciaArtistica(p); break;
				case 4: return;
				default: System.out.println("Opción inválida.");
			}
		}
	}

	private void mostrarNombre(IUsuario u) {
		if (u != null)
			System.out.println("Nombre de usuario: " + u.getNombreUsuario());
		else
			System.out.println("No hay usuario logueado.");
	}

	private void mostrarNombreCompleto(IUsuario u) {
		if (u != null)
			System.out.println("Nombre completo: " + u.getNombreCompleto());
		else
			System.out.println("No hay usuario logueado.");
	}

	private void mostrarEmail(IUsuario u) {
		if (u != null)
			System.out.println("Email: " + u.getEmail());
		else
			System.out.println("No hay usuario logueado.");
	}

	private void mostrarTelefono(IUsuario u) {
		if (u != null && u instanceof Administrador) {
			Administrador a = (Administrador) u;
			System.out.println("Teléfono: " + a.getTelefono());
		}
	}

	private void mostrarDNI(IUsuario u) {
		if (u != null && u instanceof UsuarioConDNI) {
			UsuarioConDNI uD = (UsuarioConDNI) u;
			System.out.println("DNI: " + uD.getDNI());
		}
	}

	private void mostrarIBAN(IUsuario u) {
		if (u != null && u instanceof Instructor) {
			Instructor i = (Instructor) u;
			System.out.println("IBAN: " + i.getIBAN());
		}
	}

	private void mostrarNumTarjeta(IUsuario u) {
		if (u != null && u instanceof ParticipanteExterno) {
			ParticipanteExterno pe = (ParticipanteExterno) u;
			System.out.println("Tarjeta: " + pe.getNumTarjeta());
		}
	}

	private void mostrarMatricula(IUsuario u) {
		if (u != null && u instanceof EstudianteUPM) {
			EstudianteUPM e = (EstudianteUPM) u;
			System.out.println("Matrícula: " + e.getNumMatricula());
		}
	}

	private void mostrarFechaAntiguedad(IUsuario u) {
		if (u != null && u instanceof PersonalUPM) {
			PersonalUPM pu = (PersonalUPM) u;
			System.out.println("Antigüedad: " + pu.getFechaAntiguedad());
		}
	}
	
	private String introducirNombre() {
		System.out.print("Nombre de usuario (nick): ");
		return scanner.nextLine();
	}
	
	private String introducirNombreCompleto() {
		System.out.print("Nombre completo: ");
		return scanner.nextLine();
	}

	private String introducirNuevoNombreCompleto() {
		System.out.print("Nuevo nombre completo (deje vacío para no cambiar): ");
		return scanner.nextLine();
	}

	private String introducirEmail() {
		System.out.print("Email: ");
		return scanner.nextLine();
	}

	private String introducirContrasennia() {
		System.out.print("Contrasennia: ");
		return scanner.nextLine();
	}

	private String introducirNuevaContrasennia() {
		System.out.print("Nueva contraseña (deje vacío para no cambiar): ");
		return scanner.nextLine();
	}

	private String introducirDNI() {
		System.out.print("DNI: ");
		return scanner.nextLine();
	}

	private String introducirIBAN() {
		System.out.print("IBAN('ES' seguido de 22 dígitos): ");
		return scanner.nextLine();
	}

	private String introducirNumTarjeta() {
		System.out.print("Número de tarjeta(16 dígitos): ");
		return scanner.nextLine();
	}

	private String introducirNuevoNumTarjeta() {
		System.out.print("Nuevo número de tarjeta (deje vacío para no cambiar): ");
		return scanner.nextLine();
	}

	private String introducirMatricula() {
		System.out.print("Número de matrícula: ");
		return scanner.nextLine();
	}

	private String introducirNuevaMatricula() {
		System.out.print("Nuevo número de matrícula (deje vacío para no cambiar): ");
		return scanner.nextLine();
	}

	private String introducirFechaAntiguedad() {
		System.out.print("Fecha de antigüedad (yyyy-MM-dd): ");
		return scanner.nextLine();
	}

	private boolean esAdministrador() {
		return currentUser != null && currentUser instanceof Administrador;
	}

	private int leerInt() {
		try {
			return Integer.parseInt(scanner.nextLine());
		} catch (NumberFormatException e) {
			return -1;
		}
	}

}