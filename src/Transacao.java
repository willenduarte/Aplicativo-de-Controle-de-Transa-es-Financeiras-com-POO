import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transacao {
    private BankService tipo;
    private double valor;
    private LocalDateTime dataHora;
    private String descricao;

    public Transacao(BankService tipo, double valor, LocalDateTime dataHora, String descricao) {
        this.tipo = tipo;
        this.valor = valor;
        this.dataHora = dataHora;
        this.descricao = descricao;
    }

    public BankService getTipo() { return tipo; }
    public double getValor() { return valor; }
    public LocalDateTime getDataHora() { return dataHora; }
    public String getDescricao() { return descricao; }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return dataHora.format(f) + " | " + tipo + " | " + descricao + " | R$ " + String.format("%.2f", valor);
    }
}
