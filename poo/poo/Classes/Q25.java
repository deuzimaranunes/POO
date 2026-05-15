public class Q25 {
    private int mat;
    private String nome;
    private double n1;
    private double n2;
    private double t;

    public Q25(int mat, String nome, double n1, double n2, double t) {
        this.mat = mat;
        this.nome = nome;
        this.n1 = n1;
        this.n2 = n2;
        this.t = t;
    }

    public double media(){
        return (2.5*n1+2.5*n2+2*t)/7;
    }

    public double provaFinal(){
        double mp = media();

        if(mp < 3 || mp >= 7){
            return 0;
        }
        return (50-6*mp)/4;
    }
}
