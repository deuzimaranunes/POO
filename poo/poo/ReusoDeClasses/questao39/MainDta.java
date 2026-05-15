package ReusoDeClasses.questao39;

public class MainDta {
    public static void main(String[] args) {
        EventoDelegacao evento = new EventoDelegacao();
        EventoHeranca eventoH = new EventoHeranca();

        evento.getDataeHora().setData("01/03/2004");
        evento.getDataeHora().setHorario("17:29");
        evento.setEvento("Festa");
        System.out.println(evento);

        eventoH.setData("01/03/2025");
        eventoH.setHorario("17:30");
        eventoH.setEvento("Aniversario");
        System.out.println(eventoH);
    }
}
