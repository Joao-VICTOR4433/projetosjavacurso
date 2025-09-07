package org.example.bancodoj;
import java.util.Scanner;

public class corretobancojv {
    private int conta;
    private String nome;
    private double saldo;
    private double deposito;
    private double saque;

    // Construtor
    public corretobancojv(int conta, String nome, double deposito, double saque, double saldo){
        this.conta = conta;
        this.nome = nome;
        this.saldo = saldo;
        this.deposito = deposito;
        this.saque = saque;
    }

    public void setConta(int conta){
        this.conta = conta;
    }

    public String getNome(){
        return nome;
    }

    public double getSaldo(){
        return saldo;
    }

    public double getDeposito(){
        return deposito;
    }

    public double getSaque(){
        return saque;
    }

    // Método saque que retorna saldo atualizado
    public double saque(double saldo, double depositoousaque, double valorfinal){
        if (saldo > 0){
            valorfinal = saldo - saque + deposito; // apenas atribuição
            return valorfinal;
        } else {
            System.out.println("Saldo insuficiente");
            return saldo;
        }
    }

    public void fim(double valorfinal) {
        saldo = valorfinal;
    }

    public String toString(){
        return "Bem vindo, SR " + nome +
                "\nO seu saldo inicial é " + saldo +
                "\nO saldo após as alterações é: " + saldo;
    }

    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite o numero da sua conta:");
        int conta = leitor.nextInt();
        leitor.nextLine(); // limpar buffer

        System.out.println("Digite o seu nome:");
        String nome = leitor.nextLine();

        System.out.println("Digite o saldo da conta:");
        double saldo = leitor.nextDouble();

        double deposito = 0;
        double saque = 0;

        leitor.nextLine(); // limpar buffer

        System.out.println("Quer fazer depósito?");
        String simounaodeposito = leitor.nextLine();
        if (simoounaodeposito.equalsIgnoreCase("sim")) {
            System.out.println("Qual valor do deposito?");
            deposito = leitor.nextDouble();
        }

        leitor.nextLine(); // limpar buffer

        System.out.println("Quer fazer saque?");
        String simounaosaque = leitor.nextLine();
        if (simounaosaque.equalsIgnoreCase("sim")){
            System.out.println("O valor do saque:");
            saque = leitor.nextDouble();
        }

        corretobancojv cliente = new corretobancojv(conta, nome, deposito, saque, saldo);

        double valorfinal = cliente.saque(saldo, deposito, saldo);
        cliente.fim(valorfinal);

        System.out.println("O seu extrato bancario\nCarregando...\n" + cliente);

        leitor.close();
    }
}
