package classes2;

public class DemoGenerica {
    public static void main(String[] args){
        Generica <Integer> igual = new Generica<>(5, 2, 1);
        System.out.println("\nQuantidade de atributos iguais: " + igual.ehIgual());
        System.out.println(igual.toString());

        Generica <String> compara = new Generica<> ("aluno", "ufersa", "aulas");
        System.out.println("\nQuantidade de atributos iguais: " + compara.ehIgual());
        System.out.println(compara.toString());

        Generica <Double> igualdade = new Generica<> (2.4,2.4,2.4);
        System.out.println("\nQuantidade de atributos iguais: " + igualdade.ehIgual());
        System.out.println(igualdade.toString());
    }
}
