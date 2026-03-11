
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Banco banco = new Banco();

        int opcao;
        int numeroConta = 1;

        do {

            System.out.println("\n===== Banco =====");
            System.out.println("1 Criar Conta Corrente");
            System.out.println("2 Transferir para contas");
            System.out.println("3 Depositar");
            System.out.println("4 Sacar");
            System.out.println("5 Listar Contas");
            System.out.println("6 Remover conta");
            System.out.println("7 Buscar conta");
            System.out.println("8 Sair");

            System.out.print("Escolha sua opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    System.out.println("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.println("CPF: ");
                    String cpf = scanner.nextLine();
                    
                    if(!nome.isEmpty() && !cpf.isEmpty()){
                        
                        Cliente cliente = new Cliente(nome, cpf);

                        ContaCorrente cc = new ContaCorrente(numeroConta++, cliente);

                        banco.AddConta(cc);

                        System.out.println("Conta Corrente criada!");
                        break;
                    }else{
                        System.out.println("Escreva o cadastro corretamente!");
                        break;
                    }

                case 2: 
                    System.out.println("Conta de origem: ");
                    int origem = scanner.nextInt();
                    
                    System.out.println("Conta destino: ");
                    int destino = scanner.nextInt();
                    
                    System.out.println("Valor: ");
                    double valorTransf = scanner.nextDouble();
                    
                    banco.transf(origem, destino, valorTransf);
                    break;

                case 3:

                    System.out.println("Número da conta: ");
                    int contaDeposito = scanner.nextInt();

                    Conta contaD = banco.buscarConta(contaDeposito);

                    if (contaD != null) {

                        System.out.println("Valor para depósito: ");
                        double valor = scanner.nextDouble();

                        contaD.depositar(valor);

                        System.out.println("Depósito realizado!");
                    } else {
                        System.out.println("Conta não encontrada.");
                    }

                    break;

                case 4:

                    System.out.println("Número da conta: ");
                    int contaSaque = scanner.nextInt();

                    Conta contaS = banco.buscarConta(contaSaque);

                    if (contaS != null) {

                        System.out.println("Valor para saque: ");
                        double valor = scanner.nextDouble();

                        contaS.sacar(valor);

                    } else {
                        System.out.println("Conta não encontrada.");
                    }

                    break;

                case 5:

                    banco.ListaConta();
                    break;
                    
                case 6:
                    
                    System.out.println("Número da conta: ");
                    int num = scanner.nextInt();
                    
                    boolean removido = banco.rmConta(num);
                    
                    if(removido){
                        System.out.println("Conta removida com sucesso!");
                    }else{
                        System.out.println("Conta não encontrada!");
                    }
                    break;
                    
                case 7:
                    
                    System.out.println("Número da conta: ");
                    int numConta = scanner.nextInt();
                    
                    Conta conta = banco.buscarConta(numConta);
                    if(conta != null){
                        conta.mostrarConta();
                        break;
                    }else{
                        System.out.println("Conta não encontrada!");
                        break;
                    }

                case 8:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");

            }

        } while (opcao != 8);

        scanner.close();
    }
}