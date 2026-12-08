import java.util.InputMismatchException;
import exception.RegraNegocioException;
import java.util.List;
import java.util.Scanner;
import model.Produto;
import service.EstoqueService;

public class SistemaEstoque {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int opcao;

        EstoqueService service = new EstoqueService();

        do {
            exibirMenu();

            try {
                opcao = scanner.nextInt();

                switch (opcao) {

                    case 1:
                        cadastrarProduto(scanner, service);
                        break;

                    case 2:
                        listarProdutos(service);
                        break;

                    case 3:
                        buscarProduto(scanner, service);
                        break;

                    case 4:
                        alterarProduto(scanner, service);
                        break;

                    case 5:
                        removerProduto(scanner, service);
                        break;

                    case 6:
                        registrarEntrada(scanner, service);
                        break;

                    case 7:
                        registrarSaida(scanner, service);
                        break;

                    case 8:
                        exibirRelatorio(service);
                        break;

                    case 9:
                        System.out.println("Saindo do sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (InputMismatchException e) {
                System.out.println("[ERRO] Digite apenas números inteiros!");
                scanner.nextLine(); // Limpa buffer
                opcao = 0; // Reseta o loop para o sistema não fechar
            }

        } while (opcao != 9);

        scanner.close();
    }

    public static void exibirMenu() {
        System.out.println("\n===============");
        System.out.println("SISTEMA ESTOQUE");
        System.out.println("===============");
        System.out.println("1 - Cadastrar produto");
        System.out.println("2 - Listar produtos");
        System.out.println("3 - Buscar produto");
        System.out.println("4 - Alterar produto");
        System.out.println("5 - Remover produto");
        System.out.println("6 - Registrar entrada");
        System.out.println("7 - Registrar saída");
        System.out.println("8 - Ver estoque");
        System.out.println("9 - Sair");
        System.out.print("Opção: ");
    }

    public static void cadastrarProduto(Scanner scanner, EstoqueService service) {
        scanner.nextLine();

        System.out.println("Digite o nome:");
        String nome = scanner.nextLine();

        double preco = 0.0;
        int quantidade = 0;

        try {
            System.out.println("Digite o preço:");
            preco = scanner.nextDouble();

            System.out.println("Digite a quantidade:");
            quantidade = scanner.nextInt();

        } catch (InputMismatchException e) {
            System.out.println("[ERRO] Preço e Quantidade devem ser números válidos! Cadastro cancelado.");
            scanner.nextLine(); // Limpa Buffer
            return;
        }
        scanner.nextLine();

        System.out.println("Digite a categoria:");
        String categoria = scanner.nextLine();

        try {
            service.cadastrar(nome, preco, quantidade, categoria);
            System.out.println("Produto cadastrado com sucesso!");
        } catch (RegraNegocioException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }

    public static void listarProdutos(EstoqueService service) {
        List<Produto> estoque = service.listarTodos();
        if (estoque.isEmpty()) {
            System.out.println("Nenhum produto cadastrado!");
            return;
        }

        for (Produto p : estoque) {
            p.exibirInformacoes();
        }
    }

    public static void buscarProduto(Scanner scanner, EstoqueService service) {
        scanner.nextLine();
        System.out.println("Digite o nome do produto desejado:");
        String busca = scanner.nextLine();

        Produto encontrado = service.buscarPorNome(busca);
        if (encontrado != null) {
            encontrado.exibirInformacoes();
        } else {
            System.out.println("Produto não encontrado!");
        }

    }

    public static int localizarIndiceProduto(List<Produto> estoque, String nomeProcurado) {
        for (int i = 0; i < estoque.size(); i++) {
            if (nomeProcurado.equalsIgnoreCase(estoque.get(i).getNome())) {
                return i;
            }
        }
        return -1;
    }

    public static void alterarProduto(Scanner scanner, EstoqueService service) {
        scanner.nextLine();
        System.out.println("Digite o nome do produto que deseja alterar:");
        String produtoProcurado = scanner.nextLine();

        System.out.println("Digite o novo nome:");
        String novoNome = scanner.nextLine();

        double novoPreco = 0.0;
        int novaQuantidade = 0;

        try {
            System.out.println("Digite o novo preço:");
            novoPreco = scanner.nextDouble();

            System.out.println("Digite a nova quantidade:");
            novaQuantidade = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("[ERRO] Preço e Quantidade devem ser números válidos! Alteração cancelada.");
            scanner.nextLine();
            return;
        }
        scanner.nextLine();

        System.out.println("Digite a nova categoria:");
        String novaCategoria = scanner.nextLine();

        try {
            service.alterar(produtoProcurado, novoNome, novoPreco, novaQuantidade, novaCategoria);
            System.out.println("Produto alterado com sucesso!");
        } catch (RegraNegocioException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }

    public static void removerProduto(Scanner scanner, EstoqueService service) {
        scanner.nextLine();
        System.out.println("Digite o nome do produto que deseja remover:");
        String produtoExcluir = scanner.nextLine();

        try {
            service.remover(produtoExcluir);
            System.out.println("Item removido com sucesso!");
        } catch (RegraNegocioException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }

    public static void registrarEntrada(Scanner scanner, EstoqueService service) {
        scanner.nextLine();
        System.out.println("Digite o nome do produto:");
        String produtoEntrada = scanner.nextLine();

        try {
            System.out.println("Digite a quantidade de entrada:");
            int quantidade = scanner.nextInt();

            service.registrarEntrada(produtoEntrada, quantidade);
            System.out.println("Entrada registrada com sucesso!");
        } catch (InputMismatchException e) {
            System.out.println("[ERRO] A quantidade deve ser um número inteiro!");
            scanner.nextLine();
        } catch (RegraNegocioException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }

    public static void registrarSaida(Scanner scanner, EstoqueService service) {
        scanner.nextLine();
        System.out.println("Digite o nome do produto:");
        String produtoSaida = scanner.nextLine();

        try {
            System.out.println("Digite a quantidade de saída:");
            int valorSaida = scanner.nextInt();

            service.registrarSaida(produtoSaida, valorSaida);
            System.out.println("Saída registrada com sucesso!");
        } catch (InputMismatchException e) {
            System.out.println("[ERRO] A quantidade deve ser um número inteiro!");
            scanner.nextLine();
        } catch (RegraNegocioException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }
    public static void exibirRelatorio(EstoqueService service) {
        List<Produto> estoque = service.listarTodos();
        int totalUnidades = 0;

        for (Produto p : estoque) {
            totalUnidades += p.getQuantidade();
        }

        System.out.println("\n========== RELATÓRIO DE ESTOQUE ==========");
        System.out.println("Produtos cadastrados: " + estoque.size());
        System.out.println("Total de unidades: " + totalUnidades);
        System.out.println();
        System.out.println("Produtos com estoque baixo:");

        boolean baixo = false;

        for (Produto p : estoque) {
            if (p.getQuantidade() <= 5) {
                baixo = true;
                System.out.println(p.getNome() + " - " + p.getQuantidade() + " un");
            }
        }

        if (!baixo) {
            System.out.println("Nenhum produto com estoque baixo.");
        }
    }

}