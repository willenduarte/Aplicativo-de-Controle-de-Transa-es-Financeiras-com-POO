import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Cartao {
    //Definir todas as variáveis que serão utilizadas
    private String numeroCartao;
    private double limiteTotal;
    private double limiteDisponivel;
    private double taxaJuros; // juros ao mês para compras parceladas (ex: 0.02 = 2%)
    private LocalDate dataFechamentoFatura;
    private LocalDate dataVencimentoFatura;
    private List<Compra> historicoCompras;
    private double valorFaturaAtual;

    // construtor com parâmetros
    public Cartao(String numeroCartao, double limiteTotal, double taxaJuros, LocalDate dataFechamentoFatura, LocalDate dataVencimentoFatura) {
        this.numeroCartao = numeroCartao;
        this.limiteTotal = limiteTotal;
        this.limiteDisponivel = limiteTotal;
        this.taxaJuros = taxaJuros;
        this.dataFechamentoFatura = dataFechamentoFatura;
        this.dataVencimentoFatura = dataVencimentoFatura;
        this.historicoCompras = new ArrayList<>();
        this.valorFaturaAtual = 0.0;
    }

    // construtor padrão (valores razoáveis)
    public Cartao() {
        this("0000-0000-0000-0000", 3000.0, 0.02, LocalDate.now().withDayOfMonth(1), LocalDate.now().withDayOfMonth(10));
    }

    // getters
    public String getNumeroCartao() { return numeroCartao; }
    public double getLimiteTotal() { return limiteTotal; }
    public double getLimiteDisponivel() { return limiteDisponivel; }
    public double getTaxaJuros() { return taxaJuros; }
    public LocalDate getDataFechamentoFatura() { return dataFechamentoFatura; }
    public LocalDate getDataVencimentoFatura() { return dataVencimentoFatura; }
    public double getValorFaturaAtual() { return valorFaturaAtual; }
    public List<Compra> getHistoricoCompras() { return new ArrayList<>(historicoCompras); }

    // realizar compra com parcelas e simulação de juros simples por parcela (simplificado)
    public boolean realizarCompra(String descricao, double valor, int parcelas) {
        if (valor <= 0 || parcelas <= 0) {
            System.out.println("Valores inválidos para compra.");
            return false;
        }
        if (valor > limiteDisponivel) {
            System.out.println("Compra negada: limite insuficiente.");
            return false;
        }

        double valorComJuros = valor;
        if (parcelas > 1) {
            // juros compostos simplificado sobre o total
            valorComJuros = valor * Math.pow(1 + taxaJuros, parcelas);
        }
        double valorParcela = valorComJuros / parcelas;

        Compra compra = new Compra(descricao, valor, parcelas, valorParcela, LocalDate.now());
        historicoCompras.add(compra);

        limiteDisponivel -= valor;
        valorFaturaAtual += valorComJuros;

        System.out.println("Compra registrada: " + descricao + " | Total c/ juros: R$ " + String.format("%.2f", valorComJuros));
        return true;
    }

    // pagar fatura (parcial ou total)
    public void pagarFatura(Usuario usuario, double valorPago) {
        if (valorPago <= 0) {
            System.out.println("Valor inválido.");
            return;
        }

        if (valorFaturaAtual == 0) {
            System.out.println("Fatura zerada, não é necessário pagamento.");
            return;
        }

        // pegar o valor da carteira para ter armazenado
        double saldoCarteira = usuario.getCarteira().getSaldo();

        if (saldoCarteira < valorPago) {
            System.out.println("Saldo insuficiente na carteira. Pagamento não realizado.");
            return;
        }

        // Desconta da carteira primeiro
        usuario.getCarteira().cartao(valorPago);

        if (valorPago >= valorFaturaAtual) {
            System.out.println("Fatura paga integralmente.");
            valorFaturaAtual = 0.0;
            limiteDisponivel = limiteTotal;
        } else {
            valorFaturaAtual -= valorPago;
            System.out.println("Pagamento parcial efetuado. Restam R$ "
                    + String.format("%.2f", valorFaturaAtual));
        }
    }


    // mostrar histórico (console)
    public void mostrarHistorico() {
        System.out.println("\n=== HISTÓRICO DE COMPRAS DO CARTÃO (" + numeroCartao + ") ===");
        if (historicoCompras.isEmpty()) {
            System.out.println("Nenhuma compra registrada.");
        } else {
            for (Compra c : historicoCompras) {
                System.out.println(c);
            }
        }
    }
}
