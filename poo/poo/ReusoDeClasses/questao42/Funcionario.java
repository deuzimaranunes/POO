package ReusoDeClasses.questao42;

public class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario){
        this.nome = nome;
        this.salario = salario;
    }
    
    public void aumentarSalario(double aumento){
        salario = salario + aumento;
    }

    public double ganhoAnual(){
        return salario*12 + salario;
    }

    public String toString(){
        return "Nome: " + nome + "\nSalario: " + salario;
    }
}
