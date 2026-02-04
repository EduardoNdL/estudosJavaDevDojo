package EstudoCasting;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<ServicoSalao> l1 = new ArrayList<>();

        ServicoSalao servicoSalao = new Corte();
        ServicoSalao servicoSalao1 = new Coloracao(10);

        l1.add(servicoSalao);
        l1.add(servicoSalao1);

        for (ServicoSalao salao : l1) {
            System.out.println(salao.calcularPreco());
            if(salao instanceof Coloracao c){
                System.out.println(c.getPrecoProduto());
            }
        }
    }
}
