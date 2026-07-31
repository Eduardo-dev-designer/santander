
package santander;


public class Contabancaria {
    String nomeTitular;
    float saldo;
    float depositar;
    float sacar;
    float transferir;
    double consultar;
    String alterar;
    double extrato; 
    
   void depositar(){
       System.out.println("Digite o valor a ser depositado: ");
    }
   
    void sacar(){
        System.out.println("Digite o valor a ser sacado: ");
    }
    void transferir(){
        System.out.println("Digite o valor para ser transferido: ");        
    }
    void consultar_saldo(){
        System.out.println("Consultando seu saldo bancario, aguarde: ");
    }
    void alterar_titular(){
        System.out.println("Alterando o titular aguarde: ");
    }
   
    void exibir_extrato(){
        System.out.println("Exibindo seu extrato:");    
        System.out.println("Nome do titulartitular : " + nomeTitular);
        System.out.println("O seu saldo é: " + saldo);
    }
            
            
    void sair(){
        System.out.println("Saindo...");
    }



}
            
