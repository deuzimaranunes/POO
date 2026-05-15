package ReusoDeClasses.questao42;

public class Administrativo extends Assistente{
    private String turno;
    private double adicionalNoturno;

    public Administrativo(String nome, double salario, int matricula, String turno,double adicionalNoturno){
        super(nome, salario, matricula);
        this.turno = turno;
        this.adicionalNoturno = adicionalNoturno;
    }

    public double ganhoAnual(){
        if(turno.equals("noturno")){
            return super.ganhoAnual() + adicionalNoturno*12;
        } else{
            return super.ganhoAnual();
        } 
    }
}