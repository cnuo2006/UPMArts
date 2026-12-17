package es.upm.fis202526.Model;

public enum TDisciplina {
    MUSICA, PINTURA, TEATRO;

    @Override
    public String toString() {
        switch (this) {
            case MUSICA: return "Musica";
            case PINTURA: return "Pintura";
            case TEATRO: return "Teatro";
            default: return super.toString();
        }
    }

    public static TDisciplina fromString(String texto) {
        for (TDisciplina d : values()) {
            if (d.toString().equalsIgnoreCase(texto)) return d;
        }
        throw new IllegalArgumentException("Disciplina no válida: " + texto);
    }

}
