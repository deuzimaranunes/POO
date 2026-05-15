package Arrays;

public class DemoAgenda {
    public static void main(String[] args) {
        Agenda agenda = new Agenda();
        agenda.adicionaCompromisso(new EntradaEmAgenda(10, 3, 2024, "Reunião"));
        agenda.adicionaCompromisso(new EntradaEmAgenda(10, 4, 2022, "Prova"));
        agenda.adicionaCompromisso(new EntradaEmAgenda(14, 6, 2023, "Trabalho"));
        agenda.adicionaCompromisso(new EntradaEmAgenda(19, 8, 2012, "Compromisso"));
        agenda.adicionaCompromisso(new EntradaEmAgenda(12, 5, 2024, "Aniversario"));

        agenda.listaDia(12, 5, 2024);
    }
    
}
