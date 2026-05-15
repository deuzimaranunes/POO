package ReusoDeClasses.questao39;

public class EventoDelegacao {
    private String evento;
    private DataHora dataEHora;

    public EventoDelegacao(){
        dataEHora = new DataHora();
    }

    public DataHora getDataeHora() {
        return dataEHora;
    }

    public void setEvento(String evento) {
        this.evento = evento;
    }

    @Override
    public String toString() {
        return "Evento: " + evento + "\nData e Hora: " + dataEHora.toString();
    }
}
