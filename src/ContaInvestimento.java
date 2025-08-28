// Código para a classe ContaInvestimento
public class ContaInvestimento extends Conta {

    // Construtor que chama o construtor da classe pai (Conta)
    public ContaInvestimento(Cliente cliente) {
        super(cliente);
    }

    // Método exclusivo para a ContaInvestimento
    public void render(double taxa) {
        this.saldo += this.saldo * taxa;
        System.out.println(String.format("Rendimento aplicado! Novo saldo: %.2f", this.saldo));
    }

    // Implementação do método imprimirExtrato()
    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta de Investimento ===");
        // Chama o método da classe pai para imprimir as informações comuns
        super.imprimirInfosComuns();
    }
}