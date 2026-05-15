public class PopulacaoCidade{
    public static void main(String[] args) {
        double cidadeA = 7000;
        double cidadeB = 20000;
        int ano = 0 ;

        while (cidadeA <= cidadeB){
            cidadeA = cidadeA + (cidadeA * (0.035));
            cidadeB = cidadeB + (cidadeB * (0.01));
            ano++;                    
        }

        System.out.println("Sera necessario " + ano + " anos para que a populacao da cidade A seja maior ou igual a populacao da cidade B");
    }
}