package ColecoesGenericas.questao50;
import java.util.Stack;

public class Balanceada {
    public static void main(String[] args) {
        Stack<Character> pilha = new Stack<>();
        String expressao = "(()()())";
        boolean balanceada = true;
        
        for (char c : expressao.toCharArray()) {
            if (c == '(') {
                pilha.push(c);
            } else if (c == ')') {
                if (pilha.isEmpty()) {
                    balanceada = false;
                    break;
                }
                pilha.pop();
            }
        }

        if (balanceada && pilha.isEmpty()) {
            System.out.println("A expressão está balanceada.");
        } else {
            System.out.println("A expressão não está balanceada.");
        }
    }
}

