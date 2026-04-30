import java.util.Scanner;

public class ContaTerminal {
public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o número da conta: ");
        int numeroConta = sc.nextInt();

        System.out.println("Digite o número da agência: ");
        String agencia = sc.next();

        sc.nextLine();
        
        System.out.println("Digite seu nome: ");
        String nomeTitular = sc.nextLine(); 

        System.out.println("Digite o saldo inicial: ");
        double saldoInicial = sc.nextDouble();

        System.out.println("Olá " + nomeTitular + ", obrigado por criar uma conta em nosso banco, sua agência é " + agencia + ", conta " + numeroConta + " e seu saldo inicial é de R$" + saldoInicial);

    

    }

}
