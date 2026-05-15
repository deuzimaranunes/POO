package ClassesAbstratasPolimorfismoInterfaces.questao44;

public class Funcionario{
    private String nome;
    private double salarioHora;
    private int idade;

    public Funcionario(String nome){
        this.nome = nome;
        this.salarioHora = 2.0;
        this.idade = 18;
    }

    public Funcionario(String nome, double salarioHora){
        this.nome = nome;
        this.salarioHora = salarioHora;
        this.idade = 18;
    }

    public double salarioMensal(int horasTrabalhadas){
        return salarioHora * horasTrabalhadas;
    }

    public String toString(){
        return "Nome: " + nome + "\nIdade: " + idade + "\nSalario por hora: " + salarioHora;
    }
}