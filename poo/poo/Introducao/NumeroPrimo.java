import java.util.Scanner;

public class NumeroPrimo{
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        System.out.print("digite o numero que deseja saber se é primo: ");
        int numero = scan.nextInt();
        System.out.println(verificaSeEPrimo(numero, 1,1));
        scan.close();
    }

    public static int verificaSeEPrimo(int n,int divisores,int contadorDeDivisores){
        if(n == divisores){
            if(contadorDeDivisores == 2){
                System.out.println("o número é primo");
                return 1;
            }else{
                System.out.println("o número não é primo"); 
                return 0;
            }
        }
        if(n % divisores == 0){
            return verificaSeEPrimo(n, ++divisores, ++contadorDeDivisores);
        }else{
            return verificaSeEPrimo(n, ++divisores,contadorDeDivisores);
        }
    }
}