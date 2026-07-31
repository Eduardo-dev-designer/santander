
package santander;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Santander {

   
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner (System.in);
        
        System.out.println("Titular: ");
        String nome = teclado.nextLine();
        
        System.out.println("Saldo inicial: ");
        double valorInicial = teclado.nextDouble();
        teclado.nextLine();
        
        Contabancaria conta = new Contabancaria();
        
        conta.nomeTitular = "Ana carolina";
        conta.saldo = 550.66f;
        conta.depositar = 330.58f;
        conta.sacar = 78.90f;
        conta.transferir = 5.50f;
        conta.consultar = 796.84f;
        conta.alterar = "Henrique santarem";
        
        System.out.println(" =======SISTEMA BANCARIO ========");
        System.out.println(" 1- Depositar \n 2- Sacar \n 3- Transferir \n 4- Consltar saldo \n 5- Alterar o titular \n 6- Exibir o extrato \n 7- sair ");
        
        int opcao = teclado.nextInt();
        switch (opcao) {
        
            case 1:
                System.out.println("Voce escolheu depositar:");
                break;
                
            case 2:
                System.out.println("Voce esoclheu sacar: ");
                break;
                
            case 3:
                System.out.println("Voce escolheu transferir: ");
                break;
                
            case 4: 
                System.out.println("Voce escolheu consultar seu saldo:");
                break;
                
            case 5: 
                System.out.println("Voce escolheu alterar o titular:");
                break;
                
            case 6:
                System.out.println("Exibindo seu extrato:");
                break;
                
            case 7:
                System.out.println("Saindo....:");
                break;
                
            case 8:
                System.out.println("opcao invalida:");
        
        
        }
                
       
        
        
        
        
        
        
        
    }
    
}
