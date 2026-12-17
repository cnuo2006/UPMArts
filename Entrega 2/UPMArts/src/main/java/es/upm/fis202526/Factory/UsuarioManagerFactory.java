package es.upm.fis202526.Factory;

import es.upm.fis202526.Controller.ListaUsuarios;
import es.upm.fis202526.Model.*;
import servidor.ExternalLDAP;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class UsuarioManagerFactory implements UsuarioManager {
	private static UsuarioManagerFactory instance;

	private UsuarioManagerFactory() {}

	public  static UsuarioManagerFactory getInstance() {
		if (instance == null) {
			instance = new UsuarioManagerFactory();
		}
		return instance;
	}
	@Override
	public IUsuario crearUsuario(boolean fromPersistence, Object... args) {
		if (args.length == 0) {
			throw new IllegalArgumentException("Se requiere al menos el tipo de usuario");
		}

		String tipo = (String) args[0];

		switch (tipo) {
			case "Administrador":
				return crearAdministrador(args, fromPersistence);
			case "Instructor":
				return crearInstructor(args, fromPersistence);
			case "ParticipanteExterno":
				return crearParticipanteExterno(args, fromPersistence);
			case "EstudianteUPM":
				return crearEstudianteUPM(args, fromPersistence);
			case "PersonalUPM":
				return crearPersonalUPM(args, fromPersistence);
			default:
				throw new IllegalArgumentException("Tipo de usuario no soportado: " + tipo);
		}
	}

	private IUsuario crearAdministrador(Object[] args, boolean fromPersistence) {
		// Formato: ["Administrador", nombreUsuario, nombreCompleto, email, contrasennia, telefono]
		if (args.length != 6) throw new IllegalArgumentException("Administrador necesita 5 parámetros");
		String nombreUsuario = checkString(args[1], "nombreUsuario");
		String nombreCompleto = checkString(args[2], "nombreCompleto");
		String email = checkString(args[3], "email");
		String contrasennia = checkString(args[4], "contrasennia");
		String telefono = checkString(args[5], "telefono");

		if (!fromPersistence) {
			validarNick(nombreUsuario);
			validarEmail(email, false); // no requiere UPM
			validarContrasennia(contrasennia);
		}

		return new Administrador(nombreUsuario, nombreCompleto, email, contrasennia, telefono);
	}

	private IUsuario crearInstructor(Object[] args, boolean fromPersistence) {
		// Formato: ["Instructor", nombreUsuario, nombreCompleto, email, contrasennia, DNI, IBAN]
		if (args.length != 7) throw new IllegalArgumentException("Instructor necesita 6 parámetros");
		String nombreUsuario = checkString(args[1], "nombreUsuario");
		String nombreCompleto = checkString(args[2], "nombreCompleto");
		String email = checkString(args[3], "email");
		String contrasennia = checkString(args[4], "contrasennia");
		String dni = checkString(args[5], "DNI");
		String iban = checkString(args[6], "IBAN");
		if (!fromPersistence) {
			validarNick(nombreUsuario);
			validarEmail(email, false);
			validarContrasennia(contrasennia);
			validarDNI(dni);
			validarIBAN(iban);
		}

		return new Instructor(nombreUsuario, nombreCompleto, email, contrasennia, dni, iban);
	}

	private IUsuario crearParticipanteExterno(Object[] args, boolean fromPersistence) {
		// Formato: ["ParticipanteExterno", nombreUsuario, nombreCompleto, email, contrasennia, DNI, numTarjeta]
		if (args.length != 7) throw new IllegalArgumentException("ParticipanteExterno necesita 6 parámetros");
		String nombreUsuario = checkString(args[1], "nombreUsuario");
		String nombreCompleto = checkString(args[2], "nombreCompleto");
		String email = checkString(args[3], "email");
		String contrasennia = checkString(args[4], "contrasennia");
		String dni = checkString(args[5], "DNI");
		String numTarjeta = checkString(args[6], "numTarjeta");

		if (!fromPersistence) {
			validarNick(nombreUsuario);
			validarEmail(email, false);
			validarContrasennia(contrasennia);
			validarDNI(dni);
			validarNumTarjeta(numTarjeta);
		}

		if (email.endsWith("@upm.es")) {
			throw new IllegalArgumentException("Externo no puede usar email UPM");
		}

		//verificar que el usuario no tenga de Nick Admin
		if (nombreUsuario.equals("admin")){
			throw new IllegalArgumentException("Este Nick está prohibido1.");
	}

		return new ParticipanteExterno(nombreUsuario, nombreCompleto, email, contrasennia, dni, numTarjeta);
	}

	private IUsuario crearEstudianteUPM(Object[] args, boolean fromPersistence) {
		// Formato: ["EstudianteUPM", nombreUsuario, nombreCompleto, email, contrasennia, DNI, numTarjeta, numMatricula]
		if (args.length != 8) throw new IllegalArgumentException("EstudianteUPM necesita 7 parámetros");
		String nombreUsuario = checkString(args[1], "nombreUsuario");
		String nombreCompleto = checkString(args[2], "nombreCompleto");
		String email = checkString(args[3], "email");
		String contrasennia = checkString(args[4], "contrasennia");
		String dni = checkString(args[5], "DNI");
		String numTarjeta = checkString(args[6], "numTarjeta");
		String numMatricula = checkString(args[7], "numMatricula");

		if (!fromPersistence) {
			validarNick(nombreUsuario);
			validarEmail(email, true); // debe ser UPM
			validarContrasennia(contrasennia);
			validarDNI(dni);
			validarNumTarjeta(numTarjeta);
		}

		return new EstudianteUPM(nombreUsuario, nombreCompleto, email, contrasennia, dni, numTarjeta, numMatricula);
	}

	private IUsuario crearPersonalUPM(Object[] args, boolean fromPersistence) {
		// Formato: ["PersonalUPM", nombreUsuario, nombreCompleto, email, contrasennia, DNI, numTarjeta, fechaAntiguedad, rol]
		if (args.length != 9) throw new IllegalArgumentException("PersonalUPM necesita 8 parámetros");
		String nombreUsuario = checkString(args[1], "nombreUsuario");
		String nombreCompleto = checkString(args[2], "nombreCompleto");
		String email = checkString(args[3], "email");
		String contrasennia = checkString(args[4], "contrasennia");
		String dni = checkString(args[5], "DNI");
		String numTarjeta = checkString(args[6], "numTarjeta");
		String fechaStr = checkString(args[7], "fechaAntiguedad");
		String rol = checkString(args[8], "rol");

		if (!fromPersistence) {
			validarNick(nombreUsuario);
			validarEmail(email, true);
			validarContrasennia(contrasennia);
			validarDNI(dni);
			validarNumTarjeta(numTarjeta);
		}

		if (!rol.equals("PDI") && !rol.equals("PAS")) {
			throw new IllegalArgumentException("Rol debe ser PDI o PAS");
		}
		boolean esPDI = rol.equals("PDI");

		LocalDate fechaAntiguedad;
		try {
			fechaAntiguedad = LocalDate.parse(fechaStr);
		} catch (DateTimeParseException e) {
			throw new IllegalArgumentException("Fecha de antigüedad inválida. Use formato yyyy-MM-dd");
		}

		return new PersonalUPM(nombreUsuario, nombreCompleto, email, contrasennia, dni, numTarjeta, fechaAntiguedad, esPDI);
	}

	private String checkString(Object obj, String nombreParam) {
		if (obj == null || !(obj instanceof String))
			throw new IllegalArgumentException("El parámetro '" + nombreParam + "' debe ser String no nulo");
		String str = (String) obj;
		if (str.trim().isEmpty()) {
			throw new IllegalArgumentException("El parámetro '" + nombreParam + "' no puede estar vacío");
		}
		return str;
	}

	private void validarNick(String nick) {
		if (!nick.matches("^[a-zA-Z0-9]{4,12}$")) {
			throw new IllegalArgumentException("El nick debe tener 4-12 caracteres alfanuméricos");
		}
		if (ListaUsuarios.getInstance().isNickProhibido(nick)) {
			throw new IllegalArgumentException("El nick no está permitido");
		}
	}

	private void validarEmail(String email, boolean debeSerUPM) {
		String emailMinuscula = email.trim().toLowerCase();
		if (!emailMinuscula.matches("^[a-z0-9+_.-]+@(.+)$")) {
			throw new IllegalArgumentException("Formato de email inválido");
		}

		boolean esDominioUPM = emailMinuscula.endsWith("@upm.es") || emailMinuscula.endsWith("@alumnos.upm.es");

		if (debeSerUPM && !esDominioUPM) {
			throw new IllegalArgumentException("Se requiere email UPM para un participante UPM");
		}
		if (!debeSerUPM && esDominioUPM) {
			throw new IllegalArgumentException("Un participante externo no puede usar email UPM");
		}
	}

	private void validarContrasennia(String pass) {
		if (!pass.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{12,}$")) {
			throw new IllegalArgumentException("La contraseña debe tener mínimo 12 caracteres, una mayúscula, una minúscula y un número");
		}
	}

	private void validarDNI(String dni) {
		if (!dni.matches("\\d{8}[A-Za-z]")) {
			throw new IllegalArgumentException("DNI inválido. Debe tener 8 dígitos y una letra");
		}
	}

	private void validarNumTarjeta(String tarjeta) {
		if (!tarjeta.matches("\\d{16}")) {
			throw new IllegalArgumentException("Número de tarjeta debe tener 16 dígitos");
		}
	}

	private void validarIBAN(String iban) {
		if (iban == null || iban.trim().isEmpty()) {
			throw new IllegalArgumentException("El IBAN no puede estar vacío");
		}
		String ibanLimpio = iban.trim().replaceAll("\\s+", "").toUpperCase();

		if (ibanLimpio.length() != 24) {
			throw new IllegalArgumentException("El IBAN español debe tener 24 caracteres (ES + 22 dígitos)");
		}
		// Debe empezar con "ES" y el resto solo dígitos
		if (!ibanLimpio.matches("^ES\\d{22}$")) {
			throw new IllegalArgumentException("El IBAN debe comenzar con ES y contener 22 dígitos después");
		}
	}
}