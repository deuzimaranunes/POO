package ClassesAbstratasPolimorfismoInterfaces.questao47;
public interface ItemDeBiblioteca {
    int maximoDeDiasParaEmprestimo = 14;

    boolean  estaEmprestado();
    void empresta();
    void devolve();
    String localizacao();
    String descricao();
}
