package streams.app1;

import streams.dominio.LighNovel;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StreamTest2 {
    private static List<LighNovel> lighNovels = new ArrayList<>(List.of(

            new LighNovel("Tensei Shittara", 8.99),
            new LighNovel("Overlord", 3.99),
            new LighNovel("Violet Evergarden", 5.99),
            new LighNovel("No Game no life", 2.99),
            new LighNovel("Fullmetal Alchemist", 5.99),
            new LighNovel("Kumo desuga", 1.99),
            new LighNovel("Monogatari", 4.00)

    ));
    public static void main() {

        lighNovels.sort(Comparator.comparing(LighNovel::getTitle));
        List<String> title = new ArrayList<>();
        for(LighNovel lighNovel : lighNovels){
            if(lighNovel.getPrice() >= 3){
                if (lighNovel.getPrice() <= 3){
                    title.add(lighNovel.getTitle());
                }
                if(title.size() >=3){
                    break;
                }
            }
        }


        System.out.println(lighNovels);
        System.out.println(title);
    }
}
