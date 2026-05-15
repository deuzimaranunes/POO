package Arrays;

public class EntradaEmAgenda {
    private int dia;
    private int mes;
    private int ano;
    private String assunto;

    public EntradaEmAgenda (int dia, int mes, int ano, String assunto){
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
        this.assunto = assunto;
    }

    public String toString() {
        return "Dia: " + dia + "\nMes: " + mes + "\nAno: " + ano + "\nAssunto: " + assunto;
    }
    
    public boolean ehNoDia(int d, int m, int a){
        if(this.dia == d && this.mes == m && this.ano == a){
            return true;
        }
        return false;
    }
}
