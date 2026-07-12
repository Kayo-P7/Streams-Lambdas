package streams.testes.testeComClasse;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.DoubleStream;

public class testeComClasse1 {
    static List<Produto> listProduto = new ArrayList<>(List.of(
            new Produto("Teclado", 200.99),
            new Produto("Mouse", 100.00),
            new Produto("Tv", 40.00),
            new Produto("Kindle", 2.99),
            new Produto("Notebook", 7.00)

    ));

    public static void main() {


        listProduto.stream().
                filter(lnp -> lnp.getPrice() <= 7).map(Produto::getName).
                limit(3).
                forEach(System.out::println);

        System.out.println("---------");

        Double somaTotal = listProduto.stream().
                mapToDouble(Produto::getPrice).
                sum();
        DoubleStream.of(somaTotal).
                forEach(s -> System.out.println("Soma total dos produtos: " + somaTotal));
        System.out.println("---------");



    }
}
