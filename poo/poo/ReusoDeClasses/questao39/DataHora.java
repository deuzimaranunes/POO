package ReusoDeClasses.questao39;

public class DataHora {
    private String data;
    private String horario;
    
    public void setData(String data) {
        this.data = data;
    }
    public void setHorario(String horario) {
        this.horario = horario;
    }
    
    public String toString(){
        return data + " " + horario;
    }
}
