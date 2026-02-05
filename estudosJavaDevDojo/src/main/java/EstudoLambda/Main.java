package EstudoLambda;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {
        List<String> l1 = new ArrayList<>(List.of("Ana", "Roberto", "Jorge", "Amelia", "Amanda"));

        l1.removeIf(n -> !n.startsWith("A"));

        l1.forEach(n -> System.out.println(n));

    }
}
