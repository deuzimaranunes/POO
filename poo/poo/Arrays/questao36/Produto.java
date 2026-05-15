package Arrays.questao36;

public class Produto {
    public int produto (int... n){
        int res = 1;
        for(int i = 0; i<n.length; i++){
            res = res * n[i];
        }
        return res;
    }
}
