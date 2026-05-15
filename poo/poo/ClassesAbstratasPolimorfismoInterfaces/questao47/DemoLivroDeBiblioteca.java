package ClassesAbstratasPolimorfismoInterfaces.questao47;
public class DemoLivroDeBiblioteca {
    public static void main(String[] args) {
        LivroDeBiblioteca livro1 = new LivroDeBiblioteca("É assim que acaba", "Collen Hoover", 250, 2020, false, 2, "A", "Livro de Romance");
        System.out.println(livro1);
        System.out.println(livro1.estaEmprestado());
        livro1.empresta();
        System.out.println(livro1.estaEmprestado());
        livro1.devolve();
        System.out.println(livro1.estaEmprestado());

    }
}
