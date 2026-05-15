package Arrays.questao35;
import java.util.Scanner;
import java.util.ArrayList;

public class DemoCliente {
    public static void main(String[] args) {
        ArrayList<Cliente> clientes = new ArrayList<>();
        int id = 0 ,idade,telefone;
        String nome;
        Scanner scan = new Scanner(System.in);

        while(id >= 0) {
            System.out.print("Digite o nome do cliente: ");
            nome = scan.nextLine();
            System.out.print("Digite o telefone do cliente: ");
            telefone = scan.nextInt();
            System.out.print("Digite a idade do cliente: ");
            idade = scan.nextInt();
            System.out.print("Digite o id do cliente: ");
            id = scan.nextInt();
            scan.nextLine();
            if(id >= 0){
                clientes.add(new Cliente(id, nome, idade, telefone));
            }
        }    
        for (Cliente cliente : clientes) {
            System.out.println(cliente);
        }

        scan.close();
    }
}