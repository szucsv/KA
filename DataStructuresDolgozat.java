import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataStructuresDolgozat {

    public static void main(String[] args) {
        // Hozz létre egy változót, mely fővárosok neveit tárolja. // 1 pont
        // Tartalmazza az alábbi adatokat: "Wien", "Budapest", "Prag", "Bratislava" // 2 pont
        List<String> fovarosok = new ArrayList<>(Arrays.asList("Wien", "Budapest", "Prag", "Bratislava"));

        // Írasd ki a fővárosokat! // 1 pont
        System.out.println(fovarosok);

        // Add hozzá a "Ljubljana", "Sarajevo" és "Zagreb" értékeket a fővásrosok listájához
        // az ujElemHozzaadasa() metódussal // 3 pont
        ujElemHozzaadasa(fovarosok, "Ljubljana");
        ujElemHozzaadasa(fovarosok, "Sarajevo");
        ujElemHozzaadasa(fovarosok, "Zagreb");

        // Írasd ki a fővárosokat! // 1 pont
        System.out.println(fovarosok);

        // Töröld a fővárosok listából "Sarajevo" elemet a torolElemet() metódussal // 1 pont
        torolElemet(fovarosok, "Sarajevo");

        // Írasd ki a fővárosokat! // 1 pont
        System.out.println(fovarosok);

        // Hozz létre egy változót, mely főváros, ország párokat tartalmaz. // 1 pont
        Map<String, String> fovarosOrszagParok = new HashMap<>();

        // A tartalma a főváros, ország pároknak a következő legyen:
        // "Wien", "Österreich"
        // "Budapest", "Magyarország"
        // "Ljubljana", "Slovenija" // 3 pont
        fovarosOrszagParok.put("Wien", "Österreich");
        fovarosOrszagParok.put("Budapest", "Magyarország");
        fovarosOrszagParok.put("Ljubljana", "Slovenija");

        // Írasd ki a főváros, ország párokat! // 1 pont
        System.out.println(fovarosOrszagParok);

        // Írad ki a fovarosOrszaga() metódussal, hogy mely ország fővárosa "Budapest" // 1 pont
        System.out.println(fovarosOrszaga(fovarosOrszagParok, "Budapest"));

        // Írad ki a fovarosOrszaga() metódussal, hogy mely ország fővárosa "Zagreb" // 1 pont
        System.out.println(fovarosOrszaga(fovarosOrszagParok, "Zagreb"));

        // Az ujFovarosOrszagPar() metódussal add hozzá a "Zagreb", "Hrvatska" párt a fővárosok országok párokhoz // 1 pont
        ujFovarosOrszagPar(fovarosOrszagParok, "Zagreb", "Hrvatska");

        // A torolAdatPart() metódussal törld a "Ljubljana" főváros ország párt // 1 pont
        torolAdatPart(fovarosOrszagParok, "Ljubljana");

        // A torolAdatPart() metódussal törld a "Prag" főváros ország párt
        // kezeld a felmerülő hibát és írd ki a hibát // 3 pont
        try {
            torolAdatPart(fovarosOrszagParok, "Prag");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Írasd ki a főváros, ország párokat! // 1 pont
        System.out.println(fovarosOrszagParok);
    }

    // 3 pont
    public static void ujElemHozzaadasa(List<String> list, String elem) {
        list.add(elem);
    }

    // 3 pont
    public static void torolElemet(List<String> list, String elem) {
        list.remove(elem);
    }

    // 3 pont
    public static String fovarosOrszaga(Map<String, String> countries, String capital) {
        if (countries.containsKey(capital)) {
            return countries.get(capital) + " fővárosa " + capital + ".";
        }
        return capital + " nincs az adatok között.";
    }

    // 3 pont
    public static void ujFovarosOrszagPar(Map<String, String> coutries, String capital, String country) {
        coutries.put(capital, country);
    }

    // 5 pont
    public static void torolAdatPart(Map<String, String> coutries, String capital) {
        if (!coutries.containsKey(capital)) {
            throw new IllegalArgumentException("Nincs " + capital + " főváros az adatok között");
        }
        coutries.remove(capital);
    }
}
