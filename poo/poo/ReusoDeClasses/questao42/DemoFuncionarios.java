package ReusoDeClasses.questao42;

public class DemoFuncionarios {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario("Ana", 1.700);
        System.out.println(funcionario);
        Funcionario assistente = new Assistente("luiz", 1.300, 122212);
        System.out.println(assistente);
        Funcionario tecnico = new Tecnico("Mara", 1.800, 123566, 25.50);
        System.out.println(tecnico);
        Funcionario administrativo = new Administrativo("Lucas", 1.960,123456, "noturno", 24.30);
        System.out.println(administrativo);

        System.out.println(funcionario.ganhoAnual());
        System.out.println(assistente.ganhoAnual());
        System.out.println(tecnico.ganhoAnual());
        System.out.println(administrativo.ganhoAnual());
    }
}
