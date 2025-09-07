package org.example.bancodoj;
import java.util.Scanner;
public class bancojvbrasil {
    private int conta;
    private String nome;
    private double saldo;
    private double deposito;
    private double  saque;
    public bancojvbrasil(int conta,String nome, double depositoousaque,double valorfinal,double saldo){
        this.conta=conta;
        this.nome=nome;
        this.saldo=saldo;
        this.deposito=deposito;
        this.saque=saque;
    }
    public void setConta(int conta){
        this.conta=conta;
    }
    public String getNome(){
        return nome;
    }
    public double getSaldo(){
        return saldo;
    }
    public double getDeposito(double deposito){
        return deposito;
    }
    public double getSaque(double saque){
        return saque;
    }
    public double saque(double saldo,double depositoousaque,double valorfinal){
        if (saldo>0){
            valorfinal=saldo-saque+deposito;
            return valorfinal;

        }
        else {
            System.out.println("Saldo insuficiente");
        }
        }
    public void fim(double valorfinal) {
        saldo=valorfinal;
    }
    public String toString(){
        return "Bem vindo,SR "+nome+
                "\nO seu saldo inicial é"+saldo+
                "\no saldo após as alteraçoes é:"+valorfinal;
    }
    public static void main(String[]args){
        Scanner leitor=new Scanner(System.in);
        System.out.println("Digite o numero da sua conta:");
        int conta=leitor.nextInt();
        System.out.println("Digite o seu nome:");
        String nome=leitor.next();
        System.out.println("Digite o saldo da conta:");
        double saldo=leitor.nextDouble();
        System.out.println("Quer fazer depisito?");
        String simounaodeposito=leitor.next();
        if (simoounaodeposito.equals("sim")) {
            System.out.println("Qual valor do deposito?");
            double deposito = leitor.nextInt();
        }
        System.out.println("Quer fazer saque ?");
        String simounaosaque=leitor.next();
        if (simounaosaque.equals("sim")){
            System.out.println("O valor do saque:");
            double saque=leitor.nextDouble();
        }
        bancojvbrasil cliente=new bancojvbrasil(conta,nome,saldo,deposito,saque);
        System.out.println("O seu extrato bancario"+"\n carregando..."+"\n"+cliente);

    }

}
