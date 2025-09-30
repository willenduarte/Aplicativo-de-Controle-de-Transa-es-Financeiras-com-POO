import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static List<Usuario> usuarios = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n=== BANCO FICTÍCIO ===");
            System.out.println("1 - Login");
            System.out.println("2 - Criar Conta");
            System.out.println("3 - Recuperar Senha");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    login();
                    break;
                case 2:
                    criarConta();
                    break;
                case 3:
                    recuperarSenha();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }

    // LOGIN
    public static void login() {
        System.out.print("CPF (apenas números): ");
        String cpf = sc.nextLine();
        System.out.print("Senha (4 dígitos): ");
        String senha = sc.nextLine();

        Usuario usuario = buscarUsuario(cpf, senha);
        if (usuario != null) {
            System.out.println("\nLogin realizado com sucesso!");
            InterfaceBanco.menuPrincipal(usuario);
        } else {
            System.out.println("CPF ou senha incorretos!");
        }
    }

    // CRIAR CONTA
    public static void criarConta() {
        System.out.print("Nome completo: ");
        String nome = sc.nextLine();
        System.out.print("Data de nascimento (somente números dd/MM/yyyy): ");
        String dataNascimento = sc.nextLine();
        System.out.print("CPF (11 dígitos): ");
        String cpf = sc.nextLine();
        System.out.print("Senha (4 dígitos): ");
        String senha = sc.nextLine();

        if (!dataNascimento.matches("\\d{8}")) {
            System.out.println("Data errada! digite somente os dias");
            return;
        }

        if (!cpf.matches("\\d{11}")) {
            System.out.println("CPF inválido! Deve conter 11 números.");
            return;
        }
        if (!senha.matches("\\d{4}")) {
            System.out.println("Senha inválida! Deve conter 4 dígitos.");
            return;
        }

        // verificar se já existe CPF
        if (buscarUsuarioPorCpf(cpf) != null) {
            System.out.println("Já existe um usuário com esse CPF.");
            return;
        }

        Usuario usuario = new Usuario(nome, cpf, senha, dataNascimento);
        usuarios.add(usuario);

        System.out.println("Conta criada com sucesso! Bem-vindo, " + nome + "!");
    }

    // RECUPERAR SENHA
    public static void recuperarSenha() {
        System.out.print("Digite seu CPF: ");
        String cpf = sc.nextLine();

        Usuario usuario = buscarUsuarioPorCpf(cpf);
        if (usuario != null) {
            usuario.recuperarSenha();
        } else {
            System.out.println("CPF não encontrado!");
        }
    }

    // buscar por cpf + senha (login)
    public static Usuario buscarUsuario(String cpf, String senha) {
        for (Usuario u : usuarios) {
            if (u.getCpf().equals(cpf) && u.getSenha().equals(senha)) {
                return u;
            }
        }
        return null;
    }

    // buscar só por CPF
    public static Usuario buscarUsuarioPorCpf(String cpf) {
        for (Usuario u : usuarios) {
            if (u.getCpf().equals(cpf)) return u;
        }
        return null;
    }
}