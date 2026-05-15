package classes2;

public class Generica <T> {
    private T a1;
    private T a2;
    private T a3;

    public Generica(T a1, T a2, T a3){
        this.a1 = a1;
        this.a2 = a2;
        this.a3 = a3;
    }

    public int ehIgual(){
        if (a1.equals(a2) && a1.equals(a3)){
            return 3;
        }else if (a1.equals(a2) || a1.equals(a3) || a2.equals(a3)){
            return 2;            
        }
            return 0;
    }

    public String toString(){
        return "Atributo 1: " + a1 + " Atributo 2: " + a2 + " Atributo 3: " + a3; 
    }
}
