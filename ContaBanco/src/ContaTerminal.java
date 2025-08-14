import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Boa tarde, por favor insira seru nome:");
        var name = scanner.nextLine();

        System.out.println("Insira a sua agência:");
        var agencia = scanner.nextLine();

        System.out.println("Insira o  numero da conta:");
        var conta = scanner.nextInt();

        var saldo = 237.48;

        System.out.printf("Ola %s Bem-vindo a sua conta do banco\n" +
        "Conta: %s\n" +
        "Agência: %s\n" +
        "O saldo atual da sua conta é de R$ %s", name,conta,agencia,saldo);
        }
    }

