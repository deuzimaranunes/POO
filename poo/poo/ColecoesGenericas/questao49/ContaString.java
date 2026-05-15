package ColecoesGenericas.questao49;
import java.util.TreeMap;

public class ContaString {
    public static void main(String[] args) {
        TreeMap <Character,Integer> contaCaracter = new TreeMap <>(); 
        String texto = "hello there";
        Character letra;

        for(int i = 0; i<texto.length(); i++){
            letra = texto.charAt(i);
            if(letra != ' '){
                if(contaCaracter.containsKey(letra)){
                    contaCaracter.put(letra,contaCaracter.get(letra)+1);
                } else {
                    contaCaracter.put(letra,1);
                }
            }
        }
        System.out.println(contaCaracter);
    }    
}
