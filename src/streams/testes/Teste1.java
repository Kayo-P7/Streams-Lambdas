package streams.testes;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

public class Teste1 {
    public static void main() {


        List<Integer> numeros = new ArrayList<>(
                List.of(1, 2, 3, 4, 5, 6, 7));

        numeros.stream().filter(n -> n > 3).
                map(n -> n + 5).
                forEach(n -> System.out.println(n));

        System.out.println("-------------------");

        numeros.stream().filter(n -> n > 3).
                map(n -> n + 5).
                forEach(System.out::println);
        System.out.println("-------------------");

        List<Integer> list = numeros.stream().
                filter(n -> n > 3).
                map(n -> n * 10).
                limit(2).toList();
        list.stream().forEach(System.out::println);
        System.out.println("-----------");
        List<Integer> list1 = numeros.stream().sorted(Comparator.reverseOrder()).toList();

        list1.forEach(System.out::println);
        System.out.println("----------------------");

        int somaTotal = numeros.stream().filter(n -> n > 3).
                mapToInt(n -> n * 10).sum();
        System.out.println("Soma total: " +somaTotal);

        //podemos criar uma nova stream de um unico elemento só para usar o forEach:
        IntStream.of(somaTotal).forEach(System.out::println); // ou
        IntStream.of(somaTotal).forEach(s -> System.out.println("Soma total: " +somaTotal));
        System.out.println("----------------------");

    }
}
