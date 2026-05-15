package ReusoDeClasses.questao39;

public class EventoHeranca extends DataHora {
    private String evento;

    public void setEvento(String evento) {
        this.evento = evento;
    }

    @Override
    public String toString() {
        return "Evento: " + evento + "\nData e Hora: " + super.toString();
    }
}
