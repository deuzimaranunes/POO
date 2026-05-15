package ClassesAbstratasPolimorfismoInterfaces.questao44;

public class DemoFunc {
    public static void main(String[] args) {
        Funcionario func = new Funcionario("Mara");
        Funcionario func1 = new Funcionario("Mara", 15);

        System.out.println(func);
        System.out.println("Salario mensal: " + func.salarioMensal(240));
        System.out.println();
        System.out.println(func1);
        System.out.println("Salario mensal: " + func1.salarioMensal(140));
        System.out.println();
    }
}
