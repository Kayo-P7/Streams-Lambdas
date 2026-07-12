package streams.app1;

import streams.dominio.LighNovel;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


public class StreamTest01 {
    private static List<LighNovel> lighNovels = new ArrayList<>(List.of(

            new LighNovel("Tensei Shittara", 8.99),
            new LighNovel("Overlord", 3.99),
            new LighNovel("Violet Evergarden", 5.99),
            new LighNovel("No Game no life", 2.99),
            new LighNovel("Fullmetal Alchemist", 5.99),
            new LighNovel("Kumo desuga", 1.99),
            new LighNovel("Monogatari", 4.00)

    ));

    public static void main(String[] args) {

        List<String> titles = lighNovels.stream().sorted(Comparator.comparing(LighNovel::getTitle)).
                filter(ln -> ln.getPrice() >= 3).limit(3).map(LighNovel::getTitle).collect(Collectors.toList());

        System.out.println(titles);
    }
}
