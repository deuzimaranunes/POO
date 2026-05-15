public class Q15{
    public static void main(String[] args) {
        int np = 0;
        int n = 1;
        while(np < 4){
            if(verifica(n)){
                System.out.println(n + "é perfeito");
                np ++;
            }
            n++;
        }
    }  
    public static boolean verifica(int n){
        int d = 0;
        for(int i = 1; i< n; i++){
            if (n%i==0) {
                d += i;
            }
        }
        return d == n;
    }
}