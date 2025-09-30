import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Compra {
    private String descricao;
    private double valorOriginal;
    private int parcelas;
    private double valorParcela;
    private LocalDate dataCompra;

    public Compra(String descricao, double valorOriginal, int parcelas, double valorParcela, LocalDate dataCompra) {
        this.descricao = descricao;
        this.valorOriginal = valorOriginal;
        this.parcelas = parcelas;
        this.valorParcela = valorParcela;
        this.dataCompra = dataCompra;
    }

    public String getDescricao() { return descricao; }
    public double getValorOriginal() { return valorOriginal; }
    public int getParcelas() { return parcelas; }
    public double getValorParcela() { return valorParcela; }
    public LocalDate getDataCompra() { return dataCompra; }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return descricao + " | Valor: R$ " + String.format("%.2f", valorOriginal) + " | " + parcelas + "x de R$ " + String.format("%.2f", valorParcela) + " | Data: " + dataCompra.format(f);
    }
}
