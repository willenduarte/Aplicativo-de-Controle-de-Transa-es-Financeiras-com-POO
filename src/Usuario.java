import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Usuario {
    private String nome;
    private String cpf;          // login (somente números, 11 dígitos recomendado)
    private String senha;        // 4 dígitos numéricos
    private String dataNascimento;   // usado para recuperar senha

    private Carteira carteira;
    private List<Cartao> cartoes;
    private List<Investimento> investimentos;

    public Usuario(String nome, String cpf, String senha, String dataNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.senha = senha;
        this.dataNascimento = dataNascimento;

        this.carteira = new Carteira();
        this.cartoes = new ArrayList<>();
        this.investimentos = new ArrayList<>();
    }

    // getters
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getSenha() { return senha; }
    public String getDataNascimento() { return dataNascimento; }

    public Carteira getCarteira() { return carteira; }
    public List<Cartao> getCartoes() { return cartoes; }
    public List<Investimento> getInvestimentos() { return investimentos; }

    // adicionar cartão/investimento
    public void adicionarCartao(Cartao c) { this.cartoes.add(c); }
    public void adicionarInvestimento(Investimento i) { this.investimentos.add(i); }

    // validações simples
    public boolean validarCpf() {
        return cpf != null && cpf.matches("\\d{11}");
    }

    public boolean validarSenha() {
        return senha != null && senha.matches("\\d{4}");
    }

    // retornar primeiro nome
    public String getPrimeiroNome() {
        if (nome == null || nome.trim().isEmpty()) return "";
        String[] parts = nome.trim().split("\\s+");
        return parts[0];
    }

    // recuperar senha (usa data de nascimento)
    public void recuperarSenha() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== Recuperação de Senha ===");
        System.out.print("Digite sua data de nascimento para confirmar identidade: ");
        String nascimento = sc.nextLine();

        if (nascimento.equals(this.dataNascimento)) {
            System.out.print("Digite a nova senha (4 dígitos): ");
            String novaSenha = sc.nextLine();
            if (!novaSenha.matches("\\d{4}")) {
                System.out.println("Senha inválida! Deve conter 4 dígitos numéricos.");
                return;
            }
            this.senha = novaSenha;
            System.out.println("Senha alterada com sucesso!");
        } else {
            System.out.println("Dara de nascimento não confere. Recuperação de senha negada.");
        }
    }
}
