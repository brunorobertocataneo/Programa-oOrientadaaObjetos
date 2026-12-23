public class Produto {
    private String nome;
    private double valor;
    private int quantidadeEmEstoque;

    public Produto(String nome, double valor, int quantidadeEmEstoque) {
        if (quantidadeEmEstoque < 0) {
            throw new IllegalArgumentException("A quantidade inicial do estoque não pode ser negativa.");
        }
        this.nome = nome;
        this.valor = valor;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public void escreverDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Valor: R$ " + valor);
        System.out.println("Quantidade em estoque: " + quantidadeEmEstoque);
    }

    public double calcularValorTotal() {
        return valor * quantidadeEmEstoque;
    }

    public void alterarQuantidade(int quantidade) {
        long novaQuantidade = (long) quantidadeEmEstoque + quantidade;
        if (novaQuantidade < 0) {
            System.out.println("Não é possível ter uma quantidade negativa em estoque.");
            return;
        }
        if (novaQuantidade > Integer.MAX_VALUE) {
            System.out.println("A quantidade excede o limite do estoque.");
            return;
        }
        quantidadeEmEstoque = (int) novaQuantidade;
    }

    public static void main(String[] args) {
        Produto produto = new Produto("Folha para fichario", 15, 10);
        produto.escreverDados();
        System.out.println("Valor total: R$ " + produto.calcularValorTotal());
        produto.alterarQuantidade(7);
        produto.escreverDados();
        produto.alterarQuantidade(-5);
        produto.escreverDados();
    }
}