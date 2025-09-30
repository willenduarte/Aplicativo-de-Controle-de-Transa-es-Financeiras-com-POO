import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class InterfaceBanco {

    static Scanner sc = new Scanner(System.in);

    public static void menuPrincipal(Usuario usuario) {
        // Interface geral do banco
        int opcao;
        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("Bem-vindo, " + usuario.getPrimeiroNome() + "!");
            System.out.println("Saldo atual: R$ " + String.format("%.2f", usuario.getCarteira().getSaldo()));
            System.out.println();
            System.out.println("1 - Área de Transferências");
            System.out.println("2 - Área de Cartões");
            System.out.println("3 - Área de Investimentos");
            System.out.println("4 - Extrato de Conta");
            System.out.println("0 - Logout");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    menuTransferencias(usuario);
                    break;
                case 2:
                    menuCartoes(usuario);
                    break;
                case 3:
                    menuInvestimentos(usuario);
                    break;
                case 4:
                    usuario.getCarteira().mostrarExtrato();
                    break;
                case 0:
                    System.out.println("Saindo da conta...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    // Transferencias: loop para opção inválida; operações válidas retornam ao menu principal
    private static void menuTransferencias(Usuario usuario) {
        int opcao = -1;

        while (opcao < 1 || opcao > 4) {
            System.out.println("\n--- ÁREA DE TRANSFERÊNCIAS ---");
            System.out.println("1 - Depósito");
            System.out.println("2 - Saque");
            System.out.println("3 - PIX");
            System.out.println("4 - TED");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Valor do depósito: ");
                    double valorDep = sc.nextDouble();
                    sc.nextLine();
                    usuario.getCarteira().depositar(valorDep);
                    System.out.println("Depósito realizado com sucesso!");
                    return;

                case 2:
                    System.out.print("Valor do saque: ");
                    double valorSaq = sc.nextDouble();
                    sc.nextLine();
                    usuario.getCarteira().sacar(valorSaq);
                    return;

                case 3:
                    System.out.print("Chave PIX destino: ");
                    String chave = sc.nextLine();
                    System.out.print("Valor do PIX: ");
                    double valorPix = sc.nextDouble();
                    sc.nextLine();
                    usuario.getCarteira().transferirPix(chave, valorPix, LocalDateTime.now());
                    return;

                case 4:
                    System.out.print("Banco destino: ");
                    String banco = sc.nextLine();
                    System.out.print("Conta destino: ");
                    String conta = sc.nextLine();
                    System.out.print("Valor do TED: ");
                    double valorTed = sc.nextDouble();
                    sc.nextLine();
                    usuario.getCarteira().transferirTed(banco, conta, valorTed, LocalDateTime.now());
                    return;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
    }

    // Área de Cartões com múltiplos cartões e opção de adicionar
    // Área de Cartões: loop para opções inválidas e operações válidas permanecem no mesmo menu
    private static void menuCartoes(Usuario usuario) {
        int opcao;

        do {
            System.out.println("\n--- ÁREA DE CARTÕES ---");
            List<Cartao> listaCartoes = usuario.getCartoes();

            if (listaCartoes.isEmpty()) {
                System.out.println("Você não possui cartões cadastrados.");
            } else {
                System.out.println("Cartões disponíveis:");
                for (int i = 0; i < listaCartoes.size(); i++) {
                    Cartao c = listaCartoes.get(i);
                    System.out.println((i + 1) + " - Cartão " + (i + 1) +
                            " | Limite disponível: R$ " + String.format("%.2f", c.getLimiteDisponivel()) +
                            " | Fatura atual: R$ " + String.format("%.2f", c.getValorFaturaAtual()));
                }
            }

            System.out.println("0 - Voltar");
            System.out.println("A - Adicionar novo cartão");
            System.out.print("Escolha: ");
            String escolha = sc.nextLine();

            if (escolha.equalsIgnoreCase("0")) {
                return; // volta para o menu principal
            } else if (escolha.equalsIgnoreCase("A")) {
                // criar cartão com parâmetros padrão (ou pedir ao usuário)
                Cartao novoCartao = new Cartao();
                usuario.adicionarCartao(novoCartao);
                System.out.println("Novo cartão adicionado com sucesso!");
            } else {
                try {
                    int index = Integer.parseInt(escolha) - 1;
                    List<Cartao> lista = usuario.getCartoes();
                    if (index < 0 || index >= lista.size()) {
                        System.out.println("Opção inválida!");
                        continue;
                    }

                    Cartao cartaoSelecionado = lista.get(index);

                    int opcaoCartao;
                    do {
                        System.out.println("\n--- CARTÃO " + (index + 1) + " ---");
                        System.out.println("Limite total: R$ " + String.format("%.2f", cartaoSelecionado.getLimiteTotal()));
                        System.out.println("Limite disponível: R$ " + String.format("%.2f", cartaoSelecionado.getLimiteDisponivel()));
                        System.out.println("Fatura atual: R$ " + String.format("%.2f", cartaoSelecionado.getValorFaturaAtual()));
                        System.out.println("1 - Realizar compra");
                        System.out.println("2 - Pagar fatura");
                        System.out.println("3 - Mostrar histórico de compras");
                        System.out.println("0 - Voltar");
                        System.out.print("Escolha: ");
                        opcaoCartao = sc.nextInt();
                        sc.nextLine();

                        switch (opcaoCartao) {
                            case 1:
                                System.out.print("Descrição da compra: ");
                                String desc = sc.nextLine();
                                System.out.print("Valor da compra: ");
                                double valor = sc.nextDouble();
                                sc.nextLine();
                                System.out.print("Quantidade de parcelas: ");
                                int parcelas = sc.nextInt();
                                sc.nextLine();
                                cartaoSelecionado.realizarCompra(desc, valor, parcelas);
                                break;
                            case 2:
                                System.out.print("Valor para pagar da fatura: ");
                                double valorPg = sc.nextDouble();
                                sc.nextLine();
                                cartaoSelecionado.pagarFatura(usuario, valorPg);
                                break;
                            case 3:
                                cartaoSelecionado.mostrarHistorico();
                                break;
                            case 0:
                                System.out.println("Saindo do cartão...");
                                break;
                            default:
                                System.out.println("Opção inválida!");
                        }
                    } while (opcaoCartao != 0);

                } catch (NumberFormatException e) {
                    System.out.println("Opção inválida!");
                }
            }

        } while (true);
    }

    // Área de investimentos com múltiplos investimentos e opção de adicionar
    // Área de investimentos: loop para opções inválidas e operações válidas permanecem no mesmo menu
    private static void menuInvestimentos(Usuario usuario) {

        do {
            List<Investimento> listaInvestimentos = usuario.getInvestimentos();

            System.out.println("\n--- ÁREA DE INVESTIMENTOS ---");

            if (listaInvestimentos.isEmpty()) {
                System.out.println("Você não possui investimentos cadastrados.");
            } else {
                System.out.println("Investimentos disponíveis:");
                for (int i = 0; i < listaInvestimentos.size(); i++) {
                    Investimento inv = listaInvestimentos.get(i);
                    System.out.println((i + 1) + " - " + inv.getTipo() + " | Saldo: R$ " + String.format("%.2f", inv.getSaldo()));
                }
            }

            System.out.println("0 - Voltar");
            System.out.println("A - Adicionar novo investimento");
            System.out.print("Escolha: ");
            String escolha = sc.nextLine();

            if (escolha.equalsIgnoreCase("0")) {
                return;
            } else if (escolha.equalsIgnoreCase("A")) {
                System.out.print("Tipo do investimento (Poupança/FII/Bolsa/Caixinha): ");
                String tipo = sc.nextLine();
                Investimento novoInv = new Investimento(tipo);
                usuario.adicionarInvestimento(novoInv);
                System.out.println("Novo investimento em " + tipo + " adicionado com sucesso!");
            } else {
                try {
                    int index = Integer.parseInt(escolha) - 1;
                    List<Investimento> lista = usuario.getInvestimentos();
                    if (index < 0 || index >= lista.size()) {
                        System.out.println("Opção inválida!");
                        continue;
                    }

                    Investimento investimentoSelecionado = lista.get(index);

                    int opcaoInvest;
                    do {
                        System.out.println("\n--- INVESTIMENTO: " + investimentoSelecionado.getTipo() + " ---");
                        System.out.println("Saldo atual: R$ " + String.format("%.2f", investimentoSelecionado.getSaldo()));
                        System.out.println("1 - Aplicar valor");
                        System.out.println("2 - Consultar histórico");
                        System.out.println("3 - Simular rendimento (até 4 anos)");
                        System.out.println("0 - Voltar");
                        System.out.print("Escolha: ");
                        opcaoInvest = sc.nextInt();
                        sc.nextLine();

                        switch (opcaoInvest) {
                            case 1:
                                System.out.print("Valor a aplicar: ");
                                double valor = sc.nextDouble();
                                sc.nextLine();
                                investimentoSelecionado.aplicar(usuario, valor);
                                break;
                            case 2:
                                investimentoSelecionado.consultarHistorico();
                                break;
                            case 3:
                                System.out.print("Valor a simular: ");
                                double valorSim = sc.nextDouble();
                                sc.nextLine();
                                System.out.print("Anos (máx 4): ");
                                int anos = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Taxa fixa mensal (%): ");
                                double taxa = sc.nextDouble();
                                sc.nextLine();
                                investimentoSelecionado.simularInvestimento(valorSim, anos, taxa);
                                break;
                            case 0:
                                System.out.println("Saindo do investimento...");
                                break;
                            default:
                                System.out.println("Opção inválida!");
                        }
                    } while (opcaoInvest != 0);

                } catch (NumberFormatException e) {
                    System.out.println("Opção inválida!");
                }
            }

        } while (true);
    }
}
