package ReusoDeClasses.questao42;

public class Tecnico extends Assistente{
    private double bonus;
    
    public Tecnico(String nome, double salario, int matricula, double bonus){
        super(nome, salario, matricula);
        this.bonus = bonus;
    }
    
    public double ganhoAnual(){
        return super.ganhoAnual() + bonus; 
    }
}
