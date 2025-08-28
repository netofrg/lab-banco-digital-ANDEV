// Código para a classe Main (FINAL)
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Criando o banco
        Banco banco = new Banco();
        banco.setNome("Meu Banco Digital");
        banco.setContas(new ArrayList<>());
        
        // Criando o primeiro cliente e suas contas
        Cliente venilton = new Cliente();
        venilton.setNome("Venilton");
        
        Conta cc = new ContaCorrente(venilton);
        Conta poupanca = new ContaPoupanca(venilton);
        ContaInvestimento investimento = new ContaInvestimento(venilton);

        // Adicionando as contas do Venilton ao banco
        banco.getContas().add(cc);
        banco.getContas().add(poupanca);
        banco.getContas().add(investimento);
        
        // Criando um novo cliente e suas contas
        Cliente gabi = new Cliente();
        gabi.setNome("Gabi");
        
        Conta ccGabi = new ContaCorrente(gabi);
        Conta poupancaGabi = new ContaPoupanca(gabi);

        // Adicionando as contas da Gabi ao banco
        banco.getContas().add(ccGabi);
        banco.getContas().add(poupancaGabi);
        
        // --- Demonstração de operações e extratos ---
        
        // Operações na conta do Venilton
        System.out.println("--- Operações e Extratos de Venilton ---");
        cc.depositar(250);
        cc.transferir(100, poupanca);
        cc.imprimirExtrato();
        System.out.println();
        poupanca.imprimirExtrato();
        System.out.println();
        investimento.depositar(500);
        investimento.render(0.10); 
        investimento.imprimirExtrato();
        
        System.out.println("\n----------------------------------------");
        
        // Operações na conta da Gabi
        System.out.println("--- Operações e Extratos de Gabi ---");
        ccGabi.depositar(300);
        ccGabi.transferir(50, poupancaGabi);
        ccGabi.imprimirExtrato();
        System.out.println();
        poupancaGabi.imprimirExtrato();
        
        System.out.println("\n----------------------------------------");
        
        // Exibindo o nome do banco e o total de contas
        System.out.println(String.format("Banco: %s | Total de Contas: %d", banco.getNome(), banco.getContas().size()));
    }
}