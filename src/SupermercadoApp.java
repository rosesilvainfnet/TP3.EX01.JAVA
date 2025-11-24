class Produto {

    private String nome;
    private double preco;
    private int quantidadeEstoque;

    public Produto(String nome, double preco, int quantidadeEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public void atualizarEstoque(int unidades) {
        if (this.quantidadeEstoque + unidades >= 0) {
            this.quantidadeEstoque += unidades;
            String operacao = unidades > 0 ? "adicionadas" : "removidas";
            System.out.println("-> Sucesso! " + Math.abs(unidades) + " unidades " + operacao + " de " + this.nome + ".");
        } else {
            System.out.println("-> ERRO: Estoque insuficiente.");
        }
    }

    public void exibirInformacoes() {
        System.out.println("\n--- Informações do Produto ---");
        System.out.println("Nome: " + this.nome);
        System.out.printf("Preço: R$ %.2f\n", this.preco);
        System.out.println("Estoque Atual: " + this.quantidadeEstoque + " unidades");
    }
}

public class SupermercadoApp {

    public static void main(String[] args) {

        Produto leite = new Produto("Leite Integral Piracanjuba", 6.50, 100);

        leite.exibirInformacoes();

        leite.atualizarEstoque(50);

        leite.atualizarEstoque(-20);

        leite.exibirInformacoes();
    }
}