import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Produto {
    int codigo;
    String descricao;
    double preco;
    String caminhoImagem;

    Produto(int codigo, String descricao, double preco, String caminhoImagem) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.preco = preco;
        this.caminhoImagem = caminhoImagem;
    }

    public String toString() {
        return "Código: " + codigo + ", Descrição: " + descricao + ", Preço: R$" + preco + ", Imagem: " + caminhoImagem;
    }
}

public class CadastroProdutosSimples {
    static List<Produto> produtos = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n1 - Cadastrar produto");
            System.out.println("2 - Editar produto");
            System.out.println("3 - Excluir produto");
            System.out.println("4 - Listar produtos");
            System.out.println("5 - Vender produto");
            System.out.println("0 - Sair");

            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    cadastrar();
                    break;
                case 2:
                    editar();
                    break;
                case 3:
                    excluir();
                    break;
                case 4:
                    listar();
                    break;
                case 5:
                    vender();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida");
            }

        } while (opcao != 0);
    }

    static void cadastrar() {
        System.out.print("Código do produto: ");
        int codigo = sc.nextInt();
        sc.nextLine();

        System.out.print("Descrição: ");
        String descricao = sc.nextLine();

        System.out.print("Preço: ");
        double preco = sc.nextDouble();
        sc.nextLine();

        System.out.print("Caminho da imagem: ");
        String caminhoImagem = sc.nextLine();

        produtos.add(new Produto(codigo, descricao, preco, caminhoImagem));
        System.out.println("Produto cadastrado!");
    }

    static Produto buscarProduto(int codigo) {
        for (Produto p : produtos) {
            if (p.codigo == codigo)
                return p;
        }
        return null;
    }

    static void editar() {
        System.out.print("Código do produto para editar: ");
        int codigo = sc.nextInt();
        sc.nextLine();

        Produto p = buscarProduto(codigo);
        if (p == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        System.out.print("Nova descrição (antes: " + p.descricao + "): ");
        String novaDesc = sc.nextLine();
        if (!novaDesc.isEmpty()) p.descricao = novaDesc;

        System.out.print("Novo preço (antes: " + p.preco + "): ");
        String precoStr = sc.nextLine();
        if (!precoStr.isEmpty()) p.preco = Double.parseDouble(precoStr);

        System.out.print("Novo caminho da imagem (antes: " + p.caminhoImagem + "): ");
        String novoCaminho = sc.nextLine();
        if (!novoCaminho.isEmpty()) p.caminhoImagem = novoCaminho;

        System.out.println("Produto atualizado!");
    }

    static void excluir() {
        System.out.print("Código do produto para excluir: ");
        int codigo = sc.nextInt();
        sc.nextLine();

        Produto p = buscarProduto(codigo);
        if (p == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        produtos.remove(p);
        System.out.println("Produto excluído!");
    }

    static void listar() {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        for (Produto p : produtos) {
            System.out.println(p);
        }
    }

    static void vender() {
        System.out.print("Código do produto para vender: ");
        int codigo = sc.nextInt();
        sc.nextLine();

        Produto p = buscarProduto(codigo);
        if (p == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        System.out.println("Produto vendido: " + p.descricao + " por R$" + p.preco);
    }
}
