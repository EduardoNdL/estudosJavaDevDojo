package EstudoCasting;

public class Coloracao implements ServicoSalao {
    private static final double preco = 50.0;
    private double precoProduto;

    public Coloracao(double precoProduto) {
        this.precoProduto = precoProduto;
    }

    public double getPrecoProduto() {
        return precoProduto;
    }

    public void setPrecoProduto(double precoProduto) {
        this.precoProduto = precoProduto;
    }

    @Override
    public double calcularPreco() {
        return preco + precoProduto;
    }
}
