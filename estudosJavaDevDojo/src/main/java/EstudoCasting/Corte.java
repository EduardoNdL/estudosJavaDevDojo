package EstudoCasting;

public class Corte implements ServicoSalao{
    private static final double preco = 50.0;

    @Override
    public double calcularPreco() {
        return preco;
    }
}
