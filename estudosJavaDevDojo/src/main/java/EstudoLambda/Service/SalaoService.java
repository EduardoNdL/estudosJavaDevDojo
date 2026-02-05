package EstudoLambda.Service;

import EstudoLambda.Domain.Servico;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class SalaoService {
    static List<Servico> servicoList = new ArrayList<>(List.of(new Servico("Corte", 45.0), new Servico("Barba", 30.0)));
    public static void main(String[] args) {

        findByNome("Corte").ifPresent(s -> {s.setPreco(s.getPreco() - (s.getPreco() * 0.2));
            System.out.println(s);});

        System.out.println("---------------------------");

        Optional<Servico> o1 = findByNome("Luzes");
        o1.ifPresent(s -> s.setPreco(s.getPreco() - (s.getPreco() * 0.2)));
        System.out.println(o1);

        System.out.println("---------------------------");

        Optional<Servico> o2 = findByNome("Luzes");
        o2.ifPresentOrElse(s -> s.setPreco(s.getPreco() - (s.getPreco() * 0.2)),() -> System.out.println("Serviço inexistente"));
    }

    public static Optional<Servico> findByNome(String nome){
        return findBy(s -> s.getNome().equals(nome));
    }

    public static Optional<Servico> findBy(Predicate<Servico> predicate){
        Servico found = null;
        for(Servico s : servicoList){
            if(predicate.test(s)){
                found = s;
            }
        }

        return Optional.ofNullable(found);
    }
}
