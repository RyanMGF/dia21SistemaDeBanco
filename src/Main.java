import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            double deposito, saldo, saque;
            boolean continuar = true;
            saldo = 0;
                while (continuar){
                    System.out.println("1. Ver Saldo | 2. Depositar | 3. Sacar | 4. Sair");
                    int opcao = sc.nextInt();
                    switch (opcao){
                        case 1:
                            System.out.println("Veja seu saldo: " + saldo);
                            break;
                        case 2:
                            System.out.println("Deposite o valor desejado:" );
                            deposito = sc.nextDouble();
                            saldo += deposito;
                            System.out.println("Valor do saldo atualizado: " + saldo);
                            break;
                        case 3:
                            System.out.println("Deposite o valor a sacar do saldo: ");
                            saque = sc.nextDouble();
                            if (saldo >= saque){
                                saldo -= saque;
                                System.out.printf("Saque de %.2f realizado com sucesso! ", saque);
                            } else {
                                System.out.println("Saldo insuficiente!");
                            }
                            break;

                        case 4:
                            System.out.println("Obrigado por usar nosso banco!");
                            continuar = false;
                        default:
                            System.out.println("Opção inválida");
                    }
                }
    sc.close();

    }
    }
