import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Carteira {
    private double saldo;
    private List<Transacao> historico;

    public Carteira() {
        this.saldo = 0.0;
        this.historico = new ArrayList<>();
    }

    // getter do saldo
    public double getSaldo() {
        return saldo;
    }

    // depositar
    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido.");
            return;
        }
        saldo += valor;
        registrarTransacao(BankService.DEPOSITO, valor, "Depósito");
        System.out.println("Depósito de R$ " + String.format("%.2f", valor) + " efetuado.");
    }

    // sacar
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido.");
            return;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente.");
            return;
        }
        saldo -= valor;
        registrarTransacao(BankService.SAQUE, valor, "Saque");
        System.out.println("Saque de R$ " + String.format("%.2f", valor) + " efetuado.");
    }

    // pix
    public void transferirPix(String chave, double valor, LocalDateTime data) {
        if (valor <= 0) {
            System.out.println("Valor inválido.");
            return;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente.");
            return;
        }
        saldo -= valor;
        registrarTransacao(BankService.TRANSFERENCIA, valor, "PIX para " + chave);
        System.out.println("PIX de R$ " + String.format("%.2f", valor) + " para " + chave + " agendado/emissor: " + data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
    }

    // ted
    public void transferirTed(String banco, String conta, double valor, LocalDateTime data) {
        if (valor <= 0) {
            System.out.println("Valor inválido.");
            return;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente.");
            return;
        }
        saldo -= valor;
        registrarTransacao(BankService.TRANSFERENCIA, valor, "TED para " + banco + " " + conta);
        System.out.println("TED de R$ " + String.format("%.2f", valor) + " para " + banco + " / " + conta + " agendado/emissor: " + data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
    }
    // cartão
    public void cartao(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido.");
            return;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente.");
            return;
        }
        saldo -= valor;
        registrarTransacao(BankService.CARTAO, valor, "Cartão");
        System.out.println("Valor da fatura do cartão de R$ " + String.format("%.2f", valor) + " efetuado.");
    }
    // investimento
    public void investir(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido.");
            return;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente.");
            return;
        }
        saldo -= valor;
        registrarTransacao(BankService.INVESTIMENTO, valor, "Investimento");
        System.out.println("Investimento de R$ " + String.format("%.2f", valor) + " efetuado.");
    }

    // registrar transacao centralizada
    private void registrarTransacao(BankService tipo, double valor, String descricao) {
        Transacao t = new Transacao(tipo, valor, LocalDateTime.now(), descricao);
        historico.add(t);
    }

    // retornar extrato (lista)
    public List<Transacao> consultarExtrato() {
        return new ArrayList<>(historico);
    }

    // mostrar extrato no console
    public void mostrarExtrato() {
        System.out.println("\n=== EXTRATO ===");
        if (historico.isEmpty()) {
            System.out.println("Nenhuma transação registrada.");
        } else {
            for (Transacao t : historico) {
                System.out.println(t);
            }
        }
        System.out.println("Saldo atual: R$ " + String.format("%.2f", saldo));
    }
}
