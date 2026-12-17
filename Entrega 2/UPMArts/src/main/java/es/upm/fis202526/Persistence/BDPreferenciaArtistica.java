package es.upm.fis202526.Persistence;

import es.upm.fis202526.Model.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BDPreferenciaArtistica implements IBDPreferenciaArtistica {
    private static BDPreferenciaArtistica instance;
    private static final String FILE_NAME = "preferencias.txt";

    private BDPreferenciaArtistica() {}

    public static BDPreferenciaArtistica getInstance() {
        if (instance == null) {
            instance = new BDPreferenciaArtistica();
        }
        return instance;
    }

    @Override
    public void insertar(String email, IPreferenciaArtistica preferencia) {
        List<String> lines = leerFichero();
        lines.add(email + ";" + preferencia.getDisciplina().toString() + ";" + preferencia.getNivel());
        escribirFichero(lines);
    }

    @Override
    public IPreferenciaArtistica[] consultar(String email){
        return leerFichero().stream()
                .filter(line -> line.startsWith(email + ";"))
                .map(line -> {
                    String[] parts = line.split(";");
                    TDisciplina disciplina = TDisciplina.fromString(parts[1]);
                    int nivel = Integer.parseInt(parts[2]);
                    return new PreferenciaArtistica(disciplina, nivel);
                })
                .toArray(IPreferenciaArtistica[]::new);
	}

    @Override
    public void actualizar(String email, IPreferenciaArtistica preferencia) {
        List<String> lines = leerFichero();
        List<String> newLines = new ArrayList<>();
        for (String line : lines) {
            if (line.startsWith(email + ";" + preferencia.getDisciplina().toString() + ";")) {
                newLines.add(email + ";" + preferencia.getDisciplina().toString() + ";" + preferencia.getNivel());
            } else {
                newLines.add(line);
            }
        }
        escribirFichero(newLines);
    }

    @Override
    public void borrar(String email, TDisciplina disciplina) {
        List<String> lines = leerFichero();
        lines.removeIf(line -> line.startsWith(email + ";" + disciplina + ";"));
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
            System.out.println("Error leyendo preferencias.txt: " + e.getMessage());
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
            System.out.println("Error escribiendo preferencias.txt: " + e.getMessage());
        }
    }
}
