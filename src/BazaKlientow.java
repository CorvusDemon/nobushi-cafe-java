import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BazaKlientow {
    private List<Klient> klienci;
    private static final String NAZWA_PLIKU = "Data/klienci.txt";

    public BazaKlientow() {
        klienci = new ArrayList<>();
        wczytajZPliku();
    }

    public void dodajKlienta(Klient klient) {
        if (znajdzPoNumerzeKarty(klient.pobierzNumerKarty()) != null) {
            System.out.println("Klient z numerem karty " + klient.pobierzNumerKarty() + " juz istnieje!");
            return;
        }
        klienci.add(klient);
        zapiszDoPliku();
    }

    public Klient znajdzPoNumerzeKarty(int numer) {
        for (Klient k : klienci) {
            if (k.pobierzNumerKarty() == numer) {
                return k;
            }
        }
        return null;
    }

    public void wyswietlWszystkichKlientow() {
        if (klienci.isEmpty()) {
            System.out.println("Baza klientow jest pusta.");
            return;
        }
        System.out.println("\n=== BAZA STALYCH KLIENTOW ===\n");
        for (Klient k : klienci) {
            System.out.println(k);
            System.out.println("-------------------");
        }
    }

    public void zapiszDoPliku() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(NAZWA_PLIKU))) {
            for (Klient k : klienci) {
                writer.println(k.pobierzNumerKarty() + ";" + k.pobierzImie() + ";" + k.pobierzPunkty());
            }
        } catch (IOException e) {
            System.out.println("Blad podczas zapisu bazy klientow: " + e.getMessage());
        }
    }

    public void wczytajZPliku() {
        File plik = new File(NAZWA_PLIKU);
        if (!plik.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(plik))) {
            String linia;
            while ((linia = reader.readLine()) != null) {
                String[] czesci = linia.split(";");
                if (czesci.length == 3) {
                    try {
                        int numer = Integer.parseInt(czesci[0]);
                        String imie = czesci[1];
                        int punkty = Integer.parseInt(czesci[2]);
                        klienci.add(new Klient(imie, numer, punkty));
                    } catch (NumberFormatException e) {
                        System.out.println("Bledny format linii: " + linia);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Blad odczytu pliku klientow: " + e.getMessage());
        }
    }
}