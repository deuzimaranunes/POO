package Arrays;

import java.util.ArrayList;

public class Agenda {
    private ArrayList <EntradaEmAgenda> agendaCompromissos;

    public Agenda() {
        this.agendaCompromissos = new ArrayList<>();
    }

    public void adicionaCompromisso(EntradaEmAgenda compromisso){
        agendaCompromissos.add(compromisso);
    }

    public void listaDia(int dia, int mes, int ano){
        for (EntradaEmAgenda entrada : agendaCompromissos) {
            if (entrada.ehNoDia(dia, mes, ano)){
                System.out.println(entrada);
            }
        }
    }
}
