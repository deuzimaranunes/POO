package ColecoesGenericas.questao48;
import java.util.LinkedList;

public class InverteLista {
    public static void main(String[] args) {
        LinkedList <Character> lista1 = new LinkedList <>();
        for(int i = 0; i<10; i++){
            lista1.add((char)('A' + i));
        }
        LinkedList <Character> lista2 = new LinkedList<>();
        for (int i = lista1.size()-1; i>=0; i--){
            lista2.add(lista1.get(i));
        }
        
        System.out.println(lista1);
        System.out.println(lista2);
    }
}
