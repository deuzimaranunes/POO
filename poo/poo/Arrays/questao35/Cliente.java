package Arrays.questao35;

public class Cliente{
    private int id;
    private String nome;
    private int idade;
    private int telefone;

    public Cliente (int id, String nome, int idade, int telefone){
        this.id = id;
        this.idade = idade;
        this.nome = nome;
        this.telefone = telefone;
    }

    public String toString(){
        return "ID: " + id + "\nNome: " + nome + "\nIdade: " + idade + "\nTelefone: " + telefone;
    }
}