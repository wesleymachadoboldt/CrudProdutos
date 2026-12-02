import java.sql.SQLException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class MenuProdutos {
    static Scanner teclado = new Scanner(System.in);
    static ProdutoDAO dao = new ProdutoDAO();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println();
            System.out.println("=== PRODUTOS EMPRESA A ===");
            System.out.println("1-Cadastrar  2-Listar  3-Alterar  4-Excluir");
            System.out.println("5-Buscar por código  6-Estoque baixo  7-Valor total estoque  0-Sair");
            opcao = lerInteiro("Opção: ");

            try {
                switch (opcao) {
                    case 1 -> cadastrar();
                    case 2 -> listar();
                    case 3 -> alterar();
                    case 4 -> excluir();
                    case 5 -> buscarPorCodigo();
                    case 6 -> listarEstoqueBaixo();
                    case 7 -> valorTotalEstoque();
                    case 0 -> System.out.println("Fim do programa.");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    static void cadastrar() throws SQLException {
        String codigo = lerTexto("Código: ");
        String descricao = lerTexto("Descrição: ");
        double preco = lerDecimal("Preço (R$): ");
        int estoque = lerInteiro("Estoque: ");

        Produto p = new Produto(0, codigo, descricao, preco, estoque);
        dao.inserir(p);
        System.out.println("Produto cadastrado!");
    }

    static void listar() throws SQLException {
        List<Produto> produtos = dao.listar();
        imprimirTabela(produtos);
    }

    static void alterar() throws SQLException {
        int id = lerInteiro("ID do produto: ");
        String descricao = lerTexto("Nova descrição: ");
        double preco = lerDecimal("Novo preço (R$): ");
        int estoque = lerInteiro("Novo estoque: ");

        Produto p = new Produto(id, "", descricao, preco, estoque);
        if (dao.atualizar(p) > 0) {
            System.out.println("Produto alterado!");
        } else {
            System.out.println("Nenhum produto com o ID " + id + ".");
        }
    }

    static void excluir() throws SQLException {
        int id = lerInteiro("ID do produto: ");
        String resposta = lerTexto("Confirma a exclusão (S/N)? ");
        if (resposta.equalsIgnoreCase("S")) {
            if (dao.excluir(id) > 0) {
                System.out.println("Produto excluído!");
            } else {
                System.out.println("Nenhum produto com o ID " + id + ".");
            }
        }
    }

    // Desafio 1
    static void buscarPorCodigo() throws SQLException {
        String codigo = lerTexto("Código: ");
        Produto p = dao.buscarPorCodigo(codigo);
        if (p != null) {
            System.out.printf(Locale.forLanguageTag("pt-BR"),
                    "%s - %s | R$ %.2f | estoque %d%n",
                    p.getCodigo(), p.getDescricao(), p.getPreco(), p.getEstoque());
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    // Desafio 2
    static void listarEstoqueBaixo() throws SQLException {
        int limite = lerInteiro("Limite de estoque: ");
        List<Produto> produtos = dao.listarEstoqueBaixo(limite);
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto com estoque abaixo de " + limite + ".");
        } else {
            imprimirTabela(produtos);
        }
    }

    // Desafio 3
    static void valorTotalEstoque() throws SQLException {
        double total = dao.valorTotalEstoque();
        System.out.printf(Locale.forLanguageTag("pt-BR"),
                "Valor total do estoque: R$ %.2f%n", total);
    }

    static void imprimirTabela(List<Produto> produtos) {
        System.out.printf("%-4s %-10s %-28s %10s %8s%n",
                "ID", "Código", "Descrição", "Preço", "Estoque");
        for (Produto p : produtos) {
            System.out.printf(Locale.forLanguageTag("pt-BR"),
                    "%-4d %-10s %-28s %10.2f %8d%n",
                    p.getId(), p.getCodigo(), p.getDescricao(),
                    p.getPreco(), p.getEstoque());
        }
        System.out.println(produtos.size() + " produto(s).");
    }

    // Métodos de leitura: leem a linha inteira e convertem
    static String lerTexto(String pergunta) {
        System.out.print(pergunta);
        return teclado.nextLine().trim();
    }

    static int lerInteiro(String pergunta) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(pergunta));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro.");
            }
        }
    }

    static double lerDecimal(String pergunta) {
        while (true) {
            try {
                return Double.parseDouble(lerTexto(pergunta).replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número, por exemplo 37,50.");
            }
        }
    }
}
