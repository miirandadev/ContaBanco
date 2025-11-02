import java.util.Locale;
import java.util.Scanner;

public class ContaTerminal {

    public static void main(String[] args) {
        //objetivo:
        //Exibir as mensagens ao usuario
        //obter pela classe scanner os valores digitados no terminal
        //Exibir a mensagem final, mensagem da conta criada.

        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("Número da conta");
        int numeroDaConta = scanner.nextInt();

        System.out.println("Número da Agência");
        String numeroDaAgencia = scanner.next();

        System.out.println("Nome e Sobrenome do Cliente");
        scanner.nextLine();
        String nomeCliente = scanner.nextLine();

        System.out.println("Valor inicial do saldo");
        double saldo = scanner.nextDouble();


        System.out.println("Olá, " + nomeCliente + "! Seja Bem-Vindo ao nosso banco." );
        System.out.println("Sua Agência é: " + numeroDaAgencia + ", e sua conta é: " + numeroDaConta + ". ");
        System.out.println("Você ja tem o valor " + saldo + " disponível para saque!");
    }
}