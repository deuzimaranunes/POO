import java.util.Scanner;

public class Q14 {
    public static void main(String[] args) {
        System.out.print("digite o número: ");
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for(int i = 0; i < n;i++){
            System.out.print(fibonacci(i) + " ");
        }
        scan.close();
    }

    public static int fibonacci(int n){
        if(n == 0){
            return 0;
        }else if(n == 1){
            return 1;
        }else{
            return fibonacci(n-1)+fibonacci(n-2);
        }
    }
}