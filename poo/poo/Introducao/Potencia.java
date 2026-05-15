import java.util.Scanner;

public class Potencia {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite a base: ");
        int base = scan.nextInt();
        System.out.println("Digite o expoente: ");
        int expoente = scan.nextInt();
        System.out.println("Resultado da potencia: " + potencia(base, expoente));
        scan.close();
    }

    public static int potencia(int base,int expoente){
        if(expoente == 0){
            return 1;
        }
        return base * potencia(base, expoente - 1);
    }
}