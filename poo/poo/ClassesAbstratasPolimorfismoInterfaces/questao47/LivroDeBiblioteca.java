package ClassesAbstratasPolimorfismoInterfaces.questao47;
public class LivroDeBiblioteca extends Livro implements ItemDeBiblioteca{
    private boolean emprestado;
    private int corredor;
    private String prateleira; 
    private String descricao; 

    public LivroDeBiblioteca (String titulo, String autor, int numeroDePaginas, int anoDaEdicao, boolean emprestado, int corredor, String prateleira, String descricao){
        super(titulo,autor,numeroDePaginas,anoDaEdicao);
        this.emprestado = emprestado;
        this.corredor = corredor;
        this.prateleira = prateleira;
        this.descricao = descricao;
    }

    public boolean estaEmprestado (){
        if(emprestado){
            return true;
        } else{
            return false;
        }
    }

    public void empresta(){
        if (!emprestado){
            emprestado = true;
        }
    }

    public void devolve(){
        if(emprestado)
        emprestado = false;
    }

    public String localizacao(){
        return "corredor" + corredor + ",prateleira" + prateleira;
    }

    public String descricao(){
        return "Descrição: " + descricao;
    }

    public String toString(){
        return super.toString() + "\nEsta emprestado? " + emprestado + "\nCorredor: " + corredor + "\nPrateleira: " + prateleira + "\nDescricão: " + descricao;
    }
}
