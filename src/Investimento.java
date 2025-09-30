import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Investimento {
    private String tipo; // Poupança, FII, Bolsa, Caixinha
    private double saldo;
    private List<String> historico;

    public Investimento(String tipo) {
        this.tipo = tipo;
        this.saldo = 0.0;
        this.historico = new ArrayList<>();
    }

    public String getTipo() { return tipo; }
    public double getSaldo() { return saldo; }
    public List<String> getHistorico() { return new ArrayList<>(historico); }

    // aplicar
    public void aplicar(Usuario usuario, double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido para aplicação!");
            return;
        }
        double saldoCarteira = usuario.getCarteira().getSaldo();

        if (saldoCarteira < valor) {
            System.out.println("Saldo insuficiente na carteira. Investimento não realizado.");
            return;
        }

        usuario.getCarteira().investir(valor);
        saldo += valor;
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        historico.add("Aplicação de R$ " + String.format("%.2f", valor) + " em " + tipo + " - " + LocalDateTime.now().format(f));
        System.out.println("Aplicação de R$ " + String.format("%.2f", valor) + " em " + tipo + " realizada.");
    }

    // consultar histórico
    public void consultarHistorico() {
        System.out.println("\n=== HISTÓRICO DE " + tipo.toUpperCase() + " ===");
        if (historico.isEmpty()) {
            System.out.println("Nenhuma operação realizada.");
        } else {
            for (String item : historico) {
                System.out.println(item);
            }
        }
    }

    // simulação (valor inicial, anos até 4, taxa mensal em porcentagem)
    public void simularInvestimento(double valor, int anos, double taxaMensal) {
        if (anos <= 0) {
            System.out.println("Período inválido.");
            return;
        }
        if (anos > 4) anos = 4;

        double saldoSimulado = valor;
        System.out.println("\nSimulação de rendimento para " + tipo + " (taxa mensal: " + taxaMensal + "%)");
        for (int mes = 1; mes <= anos * 12; mes++) {
            saldoSimulado += saldoSimulado * (taxaMensal / 100.0);
            if (mes % 12 == 0) {
                System.out.printf("Ano %d: R$ %.2f%n", mes / 12, saldoSimulado);
            }
        }
    }
}
