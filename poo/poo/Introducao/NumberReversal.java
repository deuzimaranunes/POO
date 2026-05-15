import java.util.Scanner;

public class NumberReversal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite um número de 3 dígitos no formato CDU: ");
        int number = scanner.nextInt();
        
        // Extrai a centena, dezena e unidade
        int centena = number / 100;
        int dezena = (number / 10) % 10;
        int unidade = number % 10;
        
        // Reconstroi o número no formato UCD
        int reversedNumber = unidade * 100 + centena * 10 + dezena;
        
        System.out.println("Número reescrito no formato UCD: " + reversedNumber);
        
        scanner.close();
    }
}
