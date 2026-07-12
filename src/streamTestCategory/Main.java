package streamTestCategory;

import streamTestCategory.enums.Category;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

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

        List<String> list = listProduto.stream().
                map(Produto::getName).
                distinct().toList();


        list.forEach(System.out::println);

        System.out.println("--------------");

        Map<Category, List<Produto>> listAgrupada = //agrupando por categoria
                listProduto.stream().
                        collect(Collectors.groupingBy(Produto::getCategory)); //collectors servem para agrupar ou extrair elementos
            listAgrupada.forEach(((categoria, listprodutos) -> {
            System.out.println("\n Categoria: " + categoria + " ---");
            listprodutos.forEach(p -> System.out.println("-" + p.getName()));
        }));

        System.out.println("--------------");

    }
}
