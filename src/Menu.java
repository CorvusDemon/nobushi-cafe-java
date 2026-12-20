import java.util.ArrayList;
import java.util.List;

public class Menu {
    private List<PozycjaMenu> pozycje;

    public Menu() {
        this.pozycje = new ArrayList<>();
    }

    public void dodajPozycje(PozycjaMenu pozycja) {
        pozycje.add(pozycja);
    }

    public void usunPozycje(String nazwa) {
        pozycje.removeIf(p -> p.pobierzNazwe().equalsIgnoreCase(nazwa));
    }

    public PozycjaMenu znajdzPozycjePoNazwie(String nazwa) {
        for (PozycjaMenu p : pozycje) {
            if (p.pobierzNazwe().equalsIgnoreCase(nazwa)) {
                return p;
            }
        }
        return null;
    }

    public void wyswietlMenu() {
        if (pozycje.isEmpty()) {
            System.out.println("Menu jest obecnie puste.");
            return;
        }

        System.out.println("\n=== MENU ===\n");
        int numer = 1;
        for (PozycjaMenu p : pozycje) {
            System.out.println(numer + ") " + p.pobierzSzczegoly());
            System.out.println("-------------------");
            numer++;
        }
    }

    // Dodana metoda dla spójności i potencjalnego użycia
    public List<PozycjaMenu> pobierzPozycje() {
        return new ArrayList<>(pozycje); // bezpieczna kopia listy
    }

    // Wypełnienie przykładowymi danymi
    public void dodajPrzykładoweDane() {
        dodajPozycje(new PozycjaJedzenie("Burger klasyczny", 28.90, "Wolowina, cheddar, sałata, pomidor, sos", 780));
        dodajPozycje(new PozycjaJedzenie("Makaron carbonara", 34.50, "Spaghetti, guanciale, jajko, parmezan", 920));
        dodajPozycje(new PozycjaNapoj("Cola", 8.50, "Klasyczna gazowana", 330, false));
        dodajPozycje(new PozycjaNapoj("IPA kraftowe", 16.00, "Chmielowe, goryczkowe", 500, true));
        dodajPozycje(new PozycjaDeser("Sernik nowojorski", 18.90, "Kremowy, na spodzie kruchym", true));
        dodajPozycje(new PozycjaDeser("Tiramisu", 22.50, "Kawa, mascarpone, biszkopty", false));
    }
}