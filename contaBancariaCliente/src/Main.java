import java.util.Scanner;

public class Main {
    // primeiro bou inicializar os dados do cliente de modo fixo. N será a pessa a inserir;








    public static void main(String[] args) {
        String nome = "Carol Biazin";
        String tipoConta = "Corrente";
        double saldo = 2500.0;

        System.out.println("*************************************");
        System.out.println("\n Dados iniciais do cliente:\n");
        System.out.println("Nome: " + nome);
        System.out.println("Tipo de conta: " + tipoConta);
        System.out.println("Saldo Inicial " + saldo);
        System.out.println("\n *************************************");

        double valor = 0;
        int opcao;
        do {
            System.out.println("Operações\n");
            System.out.println("1- Consultar saldos\n" +
                    "2- Receber valor\n" +
                    "3- Transferir valor\n" +
                    "4- Sair");
            System.out.println("\n Digite a opção desejada:");
            Scanner sc = new Scanner(System.in);
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.println("\n Seu saldo é " + saldo);
            } else if (opcao == 2) {

                System.out.println("\n Informe o valor a receber:");
                valor = sc.nextDouble();
                saldo += valor;
                System.out.println("\n Seu saldo atualizado é: " + (saldo));
            } else if (opcao == 3) {
                System.out.println("\n Informe o valor que deseja transferir:");
                valor = sc.nextDouble();
                if (valor > saldo) {
                    System.out.println("Saldo insufuciente para transferência!");
                } else {
                    saldo -= valor;
                    System.out.println("\n Seu saldo atualizado é: " + (saldo));
                }
            } else if (opcao != 4){
                System.out.println("Opção inválida!");
            }

        } while (opcao != 4);


    }
}