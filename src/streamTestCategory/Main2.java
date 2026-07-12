package streamTestCategory;

import streamTestCategory.enums.Category;

import javax.sound.sampled.Port;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.DoubleStream;

public class Main2 {
    static List<Produto> listProduto = new ArrayList<>(List.of(
            new Produto(Category.ELETRONICO, "Tv", 200.0),
            new Produto(Category.MOVEIS, "Cadeira", 20.0),
            new Produto(Category.ELETRONICO, "Notebook", 1000.0),
            new Produto(Category.VESTUARIO, "Camiseta", 70.0),
            new Produto(Category.ELETRONICO, "Fone", 11.0),
            new Produto(Category.ELETRONICO, "Kindle", 500.0),
            new Produto(Category.ELETRONICO, "Celular", 11.0),
            new Produto(Category.VESTUARIO, "Calça", 150.0),
            new Produto(Category.VESTUARIO, "Chapéu", 50.0),
            new Produto(Category.MOVEIS, "Mesa", 900.0),
            new Produto(Category.MOVEIS, "Mesa", 900.0),
            new Produto(Category.MOVEIS, "Mesa", 900.0),
            new Produto(Category.MOVEIS, "Cama", 700.0)
    ));

    public static void main() {


        boolean temBarato = listProduto.
                stream().anyMatch(p -> p.getPrice() < 20.0);
        System.out.println("Tem algum produto abaixo de 20$: " + temBarato);

        boolean todosAcimaDe = listProduto.stream().allMatch(p -> p.getPrice() > 5.0);

        System.out.println("Todos os produtos têm preços acima de 5$: " + todosAcimaDe);

        boolean nenhumPrecoInvalido = listProduto.stream().noneMatch(p -> p.getPrice() < 0.0);

        System.out.println("Não existe nenhum produto gratis:" + nenhumPrecoInvalido);

        System.out.println("--------Optional e findFirst-----");

        Optional<Produto> primeiroVestuario = listProduto.stream(). //Optional evita com que dê caso não tenha nenhum
                filter(p -> p.getCategory() == Category.VESTUARIO).findFirst();

        primeiroVestuario.ifPresent(p -> System.out.println("O primeiro produto do vestuario é: " + p.getName()));

    }
}
