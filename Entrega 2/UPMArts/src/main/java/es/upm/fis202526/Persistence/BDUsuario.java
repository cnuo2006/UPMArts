package es.upm.fis202526.Persistence;

import es.upm.fis202526.Factory.UsuarioManagerFactory;
import es.upm.fis202526.Model.*;

import java.io.*;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class BDUsuario implements IBDUsuario {
	private static BDUsuario instance;
	private static final String FILE_NAME = "usuarios.txt";

	private BDUsuario(){}

	public static BDUsuario getInstance(){
		if(instance == null){
			instance = new BDUsuario();
		}
		return instance;
	}

	@Override
	public void insertar(IUsuario usuario) {
		List<String> lines = leerFichero();
		lines.add(usuarioToLinea(usuario));
		escribirFichero(lines);
	}

	@Override
	public IUsuario seleccionar(String email) {
		return leerFichero().stream()
				.map(this::lineaToUsuario)
				.filter(u -> u.getEmail().equals(email))
				.findFirst()
				.orElse(null);
	}

	@Override
	public void actualizar(IUsuario usuario) {
		List<String> lines = leerFichero();
		List<String> newLines = new ArrayList<>();
		for (String line : lines) {
			IUsuario u = lineaToUsuario(line);
			if (u.getEmail().equals(usuario.getEmail())) {
				newLines.add(usuarioToLinea((Usuario) usuario));
			} else {
				newLines.add(line);
			}
		}
		escribirFichero(newLines);
	}

	@Override
	public void borrar(String email) {
		List<String> lines = leerFichero();
		lines.removeIf(line -> {
			IUsuario u = lineaToUsuario(line);
			return u.getEmail().equals(email);
		});
		escribirFichero(lines);
	}

	private List<String> leerFichero() {
		File f = new File(FILE_NAME);
		if (!f.exists()) return new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(f))) {
			List<String> lines = new ArrayList<>();
			String line;
			while ((line = br.readLine()) != null) lines.add(line);
			return lines;
		} catch (IOException e) {
			System.out.println("Error leyendo " + FILE_NAME + ": " + e.getMessage());
			return new ArrayList<>();
		}
	}

	private void escribirFichero(List<String> lines) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
			for (String line : lines) {
				bw.write(line);
				bw.newLine();
			}
		} catch (IOException e) {
			System.err.println("Error escribiendo " + FILE_NAME + ": " + e.getMessage());
		}
	}

	private String usuarioToLinea(IUsuario u) {
		StringBuilder sb = new StringBuilder();
		if (u instanceof EstudianteUPM) {
			EstudianteUPM e = (EstudianteUPM) u;
			sb.append("EstudianteUPM;").append(e.getEmail()).append(";")
					.append(e.getNombreUsuario()).append(";").append(e.getNombreCompleto()).append(";")
					.append(e.getContrasennia()).append(";").append(e.getDNI()).append(";")
					.append(e.getNumTarjeta()).append(";").append(e.getNumMatricula());
		} else if (u instanceof PersonalUPM) {
			PersonalUPM p = (PersonalUPM) u;
			sb.append("PersonalUPM;").append(p.getEmail()).append(";")
					.append(p.getNombreUsuario()).append(";").append(p.getNombreCompleto()).append(";")
					.append(p.getContrasennia()).append(";").append(p.getDNI()).append(";")
					.append(p.getNumTarjeta()).append(";").append(p.getFechaAntiguedad().toString()).append(";")
					.append(p.isPDI());
		} else if (u instanceof ParticipanteExterno) {
			ParticipanteExterno pe = (ParticipanteExterno) u;
			sb.append("ParticipanteExterno;").append(pe.getEmail()).append(";")
					.append(pe.getNombreUsuario()).append(";").append(pe.getNombreCompleto()).append(";")
					.append(pe.getContrasennia()).append(";").append(pe.getDNI()).append(";")
					.append(pe.getNumTarjeta());
		} else if (u instanceof Instructor) {
			Instructor i = (Instructor) u;
			sb.append("Instructor;").append(i.getEmail()).append(";")
					.append(i.getNombreUsuario()).append(";").append(i.getNombreCompleto()).append(";")
					.append(i.getContrasennia()).append(";").append(i.getDNI()).append(";")
					.append(i.getIBAN());
		} else if (u instanceof Administrador) {
			Administrador a = (Administrador) u;
			sb.append("Administrador;").append(a.getEmail()).append(";")
					.append(a.getNombreUsuario()).append(";").append(a.getNombreCompleto()).append(";")
					.append(a.getContrasennia()).append(";;").append(a.getTelefono());
		} else {
			throw new IllegalArgumentException("Tipo de usuario no soportado");
		}
		return sb.toString();
	}

	private IUsuario lineaToUsuario(String line) {
		String[] parts = line.split(";");
		String tipo = parts[0];
		String email = parts[1];
		String nick = parts[2];
		String nombreCompleto = parts[3];
		String passHash = parts[4];
		String dni = parts[5];
		switch (tipo) {
			case "EstudianteUPM":
				String tarjetaEst = parts[6];
				String matricula = parts[7];
				return UsuarioManagerFactory.getInstance().crearUsuario(
						true,
						"EstudianteUPM",
						nick,
						nombreCompleto,
						passHash,
						dni,
						tarjetaEst, matricula);
			case "PersonalUPM":
				String tarjetaPer = parts[6];
				LocalDate fechaAnt = LocalDate.parse(parts[7]);
				boolean esPDI = Boolean.parseBoolean(parts[8]);
				return UsuarioManagerFactory.getInstance().crearUsuario(
						true,
						"PersonalUPM",
						nick,
						nombreCompleto,
						email,
						passHash,
						dni,
						tarjetaPer,
						fechaAnt, esPDI);
			case "ParticipanteExterno":
				String tarjetaExt = parts[6];
				return UsuarioManagerFactory.getInstance().crearUsuario(
						true,
						"ParticipanteExterno",
						nick,
						nombreCompleto,
						email,
						passHash,
						dni, tarjetaExt);
			case "Instructor":
				String iban = parts[6];
				return UsuarioManagerFactory.getInstance().crearUsuario(
						true,
						"Instructor",
						nick,
						nombreCompleto,
						email,
						passHash,
						dni, iban);
			case "Administrador":
				String telefono = parts[6];
				return UsuarioManagerFactory.getInstance().crearUsuario(
						true,
						"Administrador",
						nick,
						nombreCompleto,
						email,
						passHash, telefono);
			default:
				throw new IllegalArgumentException("Tipo desconocido");
		}
	}
}
